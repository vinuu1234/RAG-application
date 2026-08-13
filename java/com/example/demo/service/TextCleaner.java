package com.example.demo.service;


import org.springframework.stereotype.Service;

@Service
public class TextCleaner {

    public String clean(String text) {

        if (text == null || text.isBlank()) {
            return "";
        }

        // Normalize line endings
        text = text.replace("\r\n", "\n")
                   .replace("\r", "\n");

        // Remove excessive spaces
        text = text.replaceAll("[ \t]+", " ");

        // Remove excessive blank lines
        text = text.replaceAll("\n{3,}", "\n\n");

        // Remove spaces before punctuation
        text = text.replaceAll("\\s+([,.;:])", "$1");

        // Remove strange control characters
        text = text.replaceAll("[\\p{Cntrl}&&[^\n\t]]", "");

        return text.trim();
    }
}