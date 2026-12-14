package com.rishitha.banking_knowledge_assistant.service;

import com.rishitha.banking_knowledge_assistant.model.DocumentChunk;
import com.rishitha.banking_knowledge_assistant.repository.DocumentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentService {

    private final DocumentRepository repository;

    public DocumentService(DocumentRepository repository) {
        this.repository = repository;
    }

    public void addChunk(String content) {
        repository.save(new DocumentChunk(content));
    }

    public List<DocumentChunk> getAllChunks() {
        return repository.findAll();
    }
    
    public String search(String question) {

    String query = question.toLowerCase();

    List<DocumentChunk> chunks = repository.findAll();

    // Direct search
    for (DocumentChunk chunk : chunks) {
        if (chunk.getContent().toLowerCase().contains(query)) {
            return chunk.getContent();
        }
    }

    // Word-by-word search
    String[] words = query.split("\\s+");

    for (DocumentChunk chunk : chunks) {
        String content = chunk.getContent().toLowerCase();

        for (String word : words) {
            if (word.length() > 2 && content.contains(word)) {
                return chunk.getContent();
            }
        }
    }

    return "Sorry, I couldn't find any relevant information in the banking documents.";
}
}