package com.example.demo.service;

import org.springframework.stereotype.Service;

import dev.langchain4j.model.chat.ChatModel;

@Service
public class ChatService {

    private final ChatModel chatModel;

    public ChatService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String chat(String message) {
        return chatModel.chat(message);
    }
}