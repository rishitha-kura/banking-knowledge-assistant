package com.rishitha.banking_knowledge_assistant.controller;

import com.rishitha.banking_knowledge_assistant.model.DocumentChunk;
import com.rishitha.banking_knowledge_assistant.service.ChatService;
import com.rishitha.banking_knowledge_assistant.service.DocumentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final DocumentService documentService;
    private final ChatService chatService;

    public DocumentController(DocumentService documentService,
                              ChatService chatService) {
        this.documentService = documentService;
        this.chatService = chatService;
    }

    @PostMapping("/add")
    public String addDocument(@RequestBody String content) {
        documentService.addChunk(content);
        return "Document added successfully!";
    }

    @GetMapping
    public List<DocumentChunk> getDocuments() {
        return documentService.getAllChunks();
    }

    @GetMapping("/search")
    public String search(@RequestParam String query) {
        return chatService.askQuestion(query);
    }
}