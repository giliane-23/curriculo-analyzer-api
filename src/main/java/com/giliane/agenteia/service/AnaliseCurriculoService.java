package com.giliane.agenteia.service;

import com.giliane.agenteia.dto.PerfilCandidato;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AnaliseCurriculoService {

    public PerfilCandidato analisar(String texto) {

        String textoOriginal = texto; // mantém original
        texto = texto.toLowerCase();

        PerfilCandidato perfil = new PerfilCandidato();


        String[] linhas = textoOriginal.split("\n");


        for (int i = 0; i < Math.min(5, linhas.length); i++) {

            String linhaOriginal = linhas[i].trim();
            String linhaLower = linhaOriginal.toLowerCase();

            if (linhaOriginal.isEmpty()) continue;

            if (linhaOriginal.matches(".*\\d.*")) continue;
            if (linhaOriginal.contains("@")) continue;

            if (linhaLower.contains("currículo") || linhaLower.contains("curriculo")) continue;
            if (linhaLower.contains("telefone") || linhaLower.contains("email")) continue;
            if (linhaLower.contains("objetivo") || linhaLower.contains("atuar")) continue;

            if (linhaLower.contains("pacajus") || linhaLower.contains("ce")) continue;

            if (linhaOriginal.length() > 40) continue;

            String[] palavras = linhaOriginal.split(" ");

            if (palavras.length >= 2 && palavras.length <= 4) {

                StringBuilder nomeFormatado = new StringBuilder();

                for (String palavra : palavras) {
                    nomeFormatado.append(palavra.substring(0,1).toUpperCase())
                            .append(palavra.substring(1).toLowerCase())
                            .append(" ");
                }

                perfil.setNome(nomeFormatado.toString().trim());
                break;
            }
        }


        if (perfil.getNome() == null || perfil.getNome().isEmpty()) {

            for (String linha : linhas) {
                if (linha.toLowerCase().contains("linkedin.com")) {

                    String nomeLinkedin = linha
                            .substring(linha.lastIndexOf("/") + 1)
                            .replace("-", " ");

                    String[] palavras = nomeLinkedin.split(" ");
                    StringBuilder nomeFormatado = new StringBuilder();

                    for (String palavra : palavras) {
                        if (!palavra.isEmpty()) {
                            nomeFormatado.append(palavra.substring(0,1).toUpperCase())
                                    .append(palavra.substring(1).toLowerCase())
                                    .append(" ");
                        }
                    }

                    perfil.setNome(nomeFormatado.toString().trim());
                    break;
                }
            }
        }


        if (perfil.getNome() == null || perfil.getNome().isEmpty()) {
            perfil.setNome("Nome não identificado");
        }



        List<String> habilidades = new ArrayList<>();

        if (texto.contains("java")) habilidades.add("Java");
        if (texto.contains("spring")) habilidades.add("Spring Boot");
        if (texto.contains("html")) habilidades.add("HTML");
        if (texto.contains("css")) habilidades.add("CSS");
        if (texto.contains("javascript")) habilidades.add("JavaScript");
        if (texto.contains("react")) habilidades.add("React");
        if (texto.contains("mysql")) habilidades.add("MySQL");

        perfil.setHabilidades(habilidades);

        List<String> linguagens = new ArrayList<>();

        if (texto.contains("java")) linguagens.add("Java");
        if (texto.contains("javascript")) linguagens.add("JavaScript");
        if (texto.contains("python")) linguagens.add("Python");

        perfil.setLinguagens(linguagens);


        if (texto.contains("estágio") || texto.contains("estagio") || texto.contains("junior")) {
            perfil.setNivel("Júnior");
        } else if (texto.contains("pleno")) {
            perfil.setNivel("Pleno");
        } else if (texto.contains("sênior") || texto.contains("senior")) {
            perfil.setNivel("Sênior");
        } else {
            perfil.setNivel("Não identificado");
        }


        if (texto.contains("spring") || texto.contains("java")) {
            perfil.setArea("Backend");
        } else if (texto.contains("react") || texto.contains("html")) {
            perfil.setArea("Frontend");
        } else {
            perfil.setArea("Não identificado");
        }

        return perfil;
    }
}