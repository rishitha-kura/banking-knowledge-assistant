package com.rishitha.banking_knowledge_assistant.service;

import com.rishitha.banking_knowledge_assistant.model.DocumentChunk;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {

    private final DocumentService documentService;
    private final OllamaService ollamaService;

    public ChatService(DocumentService documentService,
                       OllamaService ollamaService) {
        this.documentService = documentService;
        this.ollamaService = ollamaService;
    }

    public String askQuestion(String question) {

        List<DocumentChunk> chunks = documentService.getAllChunks();

        String questionLower = question.toLowerCase();
        StringBuilder context = new StringBuilder();

        for (DocumentChunk chunk : chunks) {

            String content = chunk.getContent().toLowerCase();
if ((questionLower.contains("deposit money")
        || questionLower.contains("deposit the money")
        || questionLower.contains("cash deposit"))
        && content.contains("deposit money")) {

    context.append(chunk.getContent()).append("\n\n");

} else if (questionLower.contains("fixed deposit")
        && content.contains("fixed deposit")) {

    context.append(chunk.getContent()).append("\n\n");
}      }

        if (context.length() == 0) {
    return "Sorry, I can only answer questions related to banking based on my knowledge base.";
}
String prompt =
    "You are a banking assistant.\n" +
    "Answer ONLY from the context below.\n" +
    "If the answer is not present in the context, say: " +
    "'Sorry, I couldn't find information about that in the banking knowledge base.'\n\n" +
    "Context:\n" +
    context.toString() +
    "\n\nQuestion: " +
    question;

        return ollamaService.askModel(prompt);
    }
}