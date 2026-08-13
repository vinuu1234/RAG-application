package com.example.demo.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.stereotype.Repository;

import com.example.demo.service.DocumentChunk;

import dev.langchain4j.data.embedding.Embedding;

@Repository
public class DocumentChunkRepository {

    private final DataSource dataSource;

    public DocumentChunkRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void save(
            DocumentChunk chunk,
            Embedding embedding) throws SQLException {

        String sql = """
                INSERT INTO document_chunks
                (chunk_number, content, embedding)
                VALUES (?, ?, ?)
                """;

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    chunk.getChunkNumber()
            );

            statement.setString(
                    2,
                    chunk.getContent()
            );

            statement.setObject(
                    3,
                    embedding.vector()
            );

            statement.executeUpdate();
        }
    }
    
    public List<DocumentChunk> searchSimilar(
            float[] queryEmbedding,
            int limit) throws SQLException {

        String sql = """
                SELECT id, chunk_number, content,
                       embedding <=> CAST(? AS vector) AS distance
                FROM document_chunks
                ORDER BY embedding <=> CAST(? AS vector)
                LIMIT ?
                """;

        String vector = toVectorString(queryEmbedding);

        List<DocumentChunk> results = new ArrayList<>();

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, vector);
            statement.setString(2, vector);
            statement.setInt(3, limit);

            try (ResultSet rs = statement.executeQuery()) {

                while (rs.next()) {

                    DocumentChunk chunk =
                            new DocumentChunk(
                                    rs.getInt("chunk_number"),
                                    rs.getString("content")
                            );

                    results.add(chunk);
                }
            }
        }

        return results;
    }

    private String toVectorString(float[] embedding) {

        StringBuilder sb = new StringBuilder("[");
        
        for (int i = 0; i < embedding.length; i++) {

            if (i > 0) {
                sb.append(",");
            }

            sb.append(embedding[i]);
        }

        sb.append("]");

        return sb.toString();
    }
}