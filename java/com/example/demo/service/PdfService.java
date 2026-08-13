package com.example.demo.service;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PdfService {

    private final TextCleaner textCleaner;
    private final DocumentChunker documentChunker;
    private final DocumentEmbeddingService documentEmbeddingService;

    public PdfService(
            TextCleaner textCleaner,
            DocumentChunker documentChunker,
            DocumentEmbeddingService documentEmbeddingService) {

        this.textCleaner = textCleaner;
        this.documentChunker = documentChunker;
        this.documentEmbeddingService = documentEmbeddingService;
    }

    public List<DocumentChunk> extractAndChunk(MultipartFile file)
            throws IOException, SQLException {

        PDDocument document = Loader.loadPDF(file.getBytes());

        try {
            PDFTextStripper stripper = new PDFTextStripper();

            String text = stripper.getText(document);

            List<DocumentChunk> chunks =
                    documentChunker.chunkText(text);

            documentEmbeddingService.saveChunks(chunks);

            return chunks;

        } finally {
            document.close();
        }
    }
}