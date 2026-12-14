package com.rishitha.banking_knowledge_assistant.controller;

import com.rishitha.banking_knowledge_assistant.model.Transaction;
import com.rishitha.banking_knowledge_assistant.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/history")
    public List<Transaction> getTransactionHistory(
            @RequestParam String accountNumber) {

        return transactionService.getTransactions(accountNumber);
    }
}