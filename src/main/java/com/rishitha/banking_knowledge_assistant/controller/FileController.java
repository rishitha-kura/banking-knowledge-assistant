package com.rishitha.banking_knowledge_assistant.controller;

import com.rishitha.banking_knowledge_assistant.service.FileLoaderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FileController {

    private final FileLoaderService fileLoaderService;

    public FileController(FileLoaderService fileLoaderService) {
        this.fileLoaderService = fileLoaderService;
    }

    @GetMapping("/banking-data")
    public String getBankingData() throws Exception {
        return fileLoaderService.loadAllBankingData();
    }
}