package com.giliane.agenteia.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class CurriculoService {

    public String extrairTexto(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new RuntimeException("Arquivo vazio");
        }

        try (PDDocument document = PDDocument.load(file.getInputStream())) {

            PDFTextStripper stripper = new PDFTextStripper();
            String texto = stripper.getText(document);

            if (texto == null || texto.isBlank()) {
                throw new RuntimeException("Não foi possível extrair texto do PDF");
            }

            return texto;

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Erro ao ler PDF: " + e.getMessage());
        }
    }
}