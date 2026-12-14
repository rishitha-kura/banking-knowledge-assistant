package com.rishitha.banking_knowledge_assistant.repository;

import com.rishitha.banking_knowledge_assistant.model.DocumentChunk;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DocumentRepository {

    private final List<DocumentChunk> chunks = new ArrayList<>();

    public void save(DocumentChunk chunk) {
        chunks.add(chunk);
    }

    public List<DocumentChunk> findAll() {
        return chunks;
    }
}