package com.rishitha.banking_knowledge_assistant.service;

import org.springframework.stereotype.Service;

@Service
public class FileLoaderService {

    private final PdfLoaderService pdfLoaderService;

    public FileLoaderService(PdfLoaderService pdfLoaderService) {
        this.pdfLoaderService = pdfLoaderService;
    }

    public String loadAllBankingData() throws Exception {

        StringBuilder data = new StringBuilder();

        data.append(pdfLoaderService.readPdf("Savings_Account_Guide.pdf"));
        data.append("\n\n");

        data.append(pdfLoaderService.readPdf("Home_Loan_Policy.pdf"));
        data.append("\n\n");

        data.append(pdfLoaderService.readPdf("Fixed_Deposit_Guide.pdf"));
        data.append("\n\n");

        data.append(pdfLoaderService.readPdf("Credit_Card_Policy.pdf"));
        data.append("\n\n");

        data.append(pdfLoaderService.readPdf("KYC_Guidelines.pdf"));

        return data.toString();
    }
}