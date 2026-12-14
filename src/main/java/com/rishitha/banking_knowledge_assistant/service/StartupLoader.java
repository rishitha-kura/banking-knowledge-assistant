package com.rishitha.banking_knowledge_assistant.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class StartupLoader {

    private final PdfLoaderService pdfLoaderService;
    private final DocumentService documentService;

    public StartupLoader(PdfLoaderService pdfLoaderService,
                         DocumentService documentService) {
        this.pdfLoaderService = pdfLoaderService;
        this.documentService = documentService;
    }

    @PostConstruct
    public void loadData() {
        try {
            documentService.addChunk(
                pdfLoaderService.readPdf("Savings_Account_Guide.pdf"));

            documentService.addChunk(
                pdfLoaderService.readPdf("Home_Loan_Policy.pdf"));

            documentService.addChunk(
                pdfLoaderService.readPdf("Fixed_Deposit_Guide.pdf"));

            documentService.addChunk(
                pdfLoaderService.readPdf("Credit_Card_Policy.pdf"));

            documentService.addChunk(
                pdfLoaderService.readPdf("KYC_Guidelines.pdf"));

            System.out.println("✅ All PDFs loaded successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}