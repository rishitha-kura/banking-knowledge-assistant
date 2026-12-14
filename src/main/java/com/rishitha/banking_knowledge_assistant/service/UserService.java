package com.rishitha.banking_knowledge_assistant.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rishitha.banking_knowledge_assistant.model.User;
import com.rishitha.banking_knowledge_assistant.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionService transactionService;

    // Create Account
    public User createAccount(User user) {
        user.setAccountNumber("ACC" + System.currentTimeMillis());
        user.setBalance(0.0);
        user.setKycStatus("PENDING");
        user.setCreatedAt(java.time.LocalDate.now().toString());

        return userRepository.save(user);
    }

    // Login
    public User login(String email, String password) {
        return userRepository
                .findByEmailAndPassword(email, password)
                .orElse(null);
    }

    // Deposit Money
    public User deposit(String accountNumber, Double amount) {
        User user = userRepository.findByAccountNumber(accountNumber).orElse(null);

        if (user != null) {
            user.setBalance(user.getBalance() + amount);
            User updatedUser = userRepository.save(user);

            // Save transaction
            transactionService.saveTransaction(
                    accountNumber,
                    "DEPOSIT",
                    amount
            );

            return updatedUser;
        }

        return null;
    }

    // Withdraw Money
    public User withdraw(String accountNumber, Double amount) {
        User user = userRepository.findByAccountNumber(accountNumber).orElse(null);

        if (user != null && user.getBalance() >= amount) {
            user.setBalance(user.getBalance() - amount);
            User updatedUser = userRepository.save(user);

            // Save transaction
            transactionService.saveTransaction(
                    accountNumber,
                    "WITHDRAW",
                    amount
            );

            return updatedUser;
        }

        return null;
    }

    // Get User by Account Number
    public User getUserByAccountNumber(String accountNumber) {
        return userRepository
                .findByAccountNumber(accountNumber)
                .orElse(null);
    }
    public String transferMoney(String fromAccount,
                            String toAccount,
                            Double amount) {

    User sender = userRepository.findByAccountNumber(fromAccount).orElse(null);
    User receiver = userRepository.findByAccountNumber(toAccount).orElse(null);

    if (sender == null || receiver == null) {
        return "Invalid account number.";
    }

    if (sender.getBalance() < amount) {
        return "Insufficient balance.";
    }

    sender.setBalance(sender.getBalance() - amount);
    receiver.setBalance(receiver.getBalance() + amount);

    userRepository.save(sender);
    userRepository.save(receiver);

    transactionService.saveTransaction(fromAccount, "TRANSFER_OUT", amount);
    transactionService.saveTransaction(toAccount, "TRANSFER_IN", amount);

    return "Money transferred successfully!";
}
}