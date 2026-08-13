package com.example.demo.service;


import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.repository.DocumentChunkRepository;

import dev.langchain4j.data.embedding.Embedding;

@Service
public class RagService {

    private final EmbeddingService embeddingService;
    private final DocumentChunkRepository repository;

    public RagService(
            EmbeddingService embeddingService,
            DocumentChunkRepository repository) {

        this.embeddingService = embeddingService;
        this.repository = repository;
    }

    public List<DocumentChunk> search(String question)
            throws SQLException {

        // 1. Convert user's question into an embedding
        Embedding questionEmbedding =
                embeddingService.createEmbedding(question);

        // 2. Get the vector
        float[] queryVector =
                questionEmbedding.vector();

        System.out.println(
                "Question embedding dimensions: "
                + queryVector.length);

        // 3. Search PostgreSQL for the most similar chunks
        List<DocumentChunk> results =
                repository.searchSimilar(
                        queryVector,
                        3);

        // 4. Print results for testing
        System.out.println("Similar chunks found:");

        for (DocumentChunk chunk : results) {

            System.out.println(
                    "Chunk "
                    + chunk.getChunkNumber()
                    + ": "
                    + chunk.getContent());
        }

        return results;
    }
}