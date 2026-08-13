package com.example.demo.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "document_chunks")
public class DocumentChunkEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "chunk_number", nullable = false)
    private Integer chunkNumber;

    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String content;

    // We will handle the pgvector column separately.
    // Do NOT map embedding as a normal String or double[] yet.

    public Long getId() {
        return id;
    }

    public Integer getChunkNumber() {
        return chunkNumber;
    }

    public void setChunkNumber(Integer chunkNumber) {
        this.chunkNumber = chunkNumber;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}