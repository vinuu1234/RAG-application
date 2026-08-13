package com.example.demo.service;

public class DocumentChunk {

    private int chunkNumber;
    private String content;

    public DocumentChunk(int chunkNumber, String content) {
        this.chunkNumber = chunkNumber;
        this.content = content;
    }

    public int getChunkNumber() {
        return chunkNumber;
    }

    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return "DocumentChunk{" +
                "chunkNumber=" + chunkNumber +
                ", content='" + content + '\'' +
                '}';
    }
}