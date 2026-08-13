package com.example.demo.service;

import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.repository.DocumentChunkRepository;

import dev.langchain4j.data.embedding.Embedding;

@Service
public class DocumentEmbeddingService {

    private final EmbeddingService embeddingService;
    private final DocumentChunkRepository repository;

    public DocumentEmbeddingService(
            EmbeddingService embeddingService,
            DocumentChunkRepository repository) {

        this.embeddingService = embeddingService;
        this.repository = repository;
    }

    public void saveChunks(List<DocumentChunk> chunks)
            throws SQLException {

        for (DocumentChunk chunk : chunks) {

            System.out.println(
                    "Creating embedding for chunk: "
                    + chunk.getChunkNumber());

            Embedding embedding =
                    embeddingService.createEmbedding(
                            chunk.getContent());

            System.out.println(
                    "Embedding dimensions: "
                    + embedding.vector().length);

            repository.save(chunk, embedding);
        }
    }
}