package com.rishitha.banking_knowledge_assistant.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rishitha.banking_knowledge_assistant.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmailAndPassword(String email, String password);
    Optional<User> findByAccountNumber(String accountNumber);

}