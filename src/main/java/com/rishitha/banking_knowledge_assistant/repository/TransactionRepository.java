package com.rishitha.banking_knowledge_assistant.repository;

import com.rishitha.banking_knowledge_assistant.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByAccountNumber(String accountNumber);

}