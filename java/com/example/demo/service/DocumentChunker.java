package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;


@Service
public class DocumentChunker {

    private static final int CHUNK_SIZE = 500;
    private static final int OVERLAP = 50;

    public List<DocumentChunk> chunkText(String text) {

        List<DocumentChunk> chunks = new ArrayList<>();

        if (text == null || text.isBlank()) {
            return chunks;
        }

        int start = 0;
        int chunkNumber = 1;

        while (start < text.length()) {

            int end = Math.min(start + CHUNK_SIZE, text.length());

            String content = text.substring(start, end).trim();

            if (!content.isBlank()) {

                chunks.add(
                    new DocumentChunk(
                        chunkNumber++,
                        content
                    )
                );
            }

            if (end == text.length()) {
                break;
            }

            start = end - OVERLAP;
        }

        return chunks;
    }
}