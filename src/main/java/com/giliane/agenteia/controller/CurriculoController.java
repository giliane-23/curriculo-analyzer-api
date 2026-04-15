package com.giliane.agenteia.controller;

import com.giliane.agenteia.dto.PerfilCandidato;
import com.giliane.agenteia.service.CurriculoService;
import com.giliane.agenteia.service.AnaliseCurriculoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/curriculo")
public class CurriculoController {

    private final CurriculoService curriculoService;
    private final AnaliseCurriculoService analiseCurriculoService;

    public CurriculoController(CurriculoService curriculoService,
                               AnaliseCurriculoService analiseCurriculoService) {
        this.curriculoService = curriculoService;
        this.analiseCurriculoService = analiseCurriculoService;
    }

    @PostMapping("/upload")
    public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file) {

        try {
            // 1. extrai texto do PDF
            String texto = curriculoService.extrairTexto(file);

            // 2. analisa (SEM IA)
            PerfilCandidato perfil = analiseCurriculoService.analisar(texto);

            // 3. retorna
            return ResponseEntity.ok(perfil);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }

    // 🔥 endpoint de teste (importante pro GitHub)
    @GetMapping("/teste")
    public ResponseEntity<PerfilCandidato> teste() {

        String textoFake = """
                Giliane Rodrigues
                Desenvolvedora Java
                Experiência com Spring Boot, MySQL, HTML, CSS
                Estágio em desenvolvimento backend
                """;

        PerfilCandidato perfil = analiseCurriculoService.analisar(textoFake);

        return ResponseEntity.ok(perfil);
    }
}