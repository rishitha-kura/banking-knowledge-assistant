package com.rishitha.banking_knowledge_assistant.model;

public class DocumentChunk {

    private String content;

    public DocumentChunk() {
    }

    public DocumentChunk(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}