package com.example.demo.controller;


import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.service.DocumentChunk;
import com.example.demo.service.PdfService;
import com.example.demo.service.RagService;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final PdfService pdfService;
    
    private final RagService ragService;

    public DocumentController(
            PdfService pdfService,
            RagService ragService) {

        this.pdfService = pdfService;
        this.ragService = ragService;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadPdf(
            @RequestParam("file") MultipartFile file)
            throws IOException, SQLException {

        // Extract PDF text, create chunks,
        // generate embeddings and save into PostgreSQL
        List<DocumentChunk> chunks =
                pdfService.extractAndChunk(file);

        return ResponseEntity.ok(
                "PDF uploaded successfully. "
                        + chunks.size()
                        + " chunks stored."
        );
    }
    
    @PostMapping("/search")
    public ResponseEntity<List<DocumentChunk>> search(
            @RequestParam("question") String question)
            throws SQLException {

        List<DocumentChunk> results =
                ragService.search(question);

        return ResponseEntity.ok(results);
    }
}