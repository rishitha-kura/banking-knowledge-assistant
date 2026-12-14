package com.rishitha.banking_knowledge_assistant.service;

import com.rishitha.banking_knowledge_assistant.model.Transaction;
import com.rishitha.banking_knowledge_assistant.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    public Transaction saveTransaction(String accountNumber,
                                       String type,
                                       Double amount) {

        Transaction transaction = new Transaction();
        transaction.setAccountNumber(accountNumber);
        transaction.setType(type);
        transaction.setAmount(amount);
        transaction.setTransactionDate(LocalDate.now().toString());

        return transactionRepository.save(transaction);
    }

    public List<Transaction> getTransactions(String accountNumber) {
        return transactionRepository.findByAccountNumber(accountNumber);
    }
}