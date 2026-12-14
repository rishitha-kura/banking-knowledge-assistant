package com.rishitha.banking_knowledge_assistant.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String email;
    private String phone;
    private String password;
    private String accountNumber;
private Double balance;
private String kycStatus;
private String createdAt;

    public User() {
    }

    public User(String fullName, String email, String phone, String password,
         String accountNumber, Double balance, String kycStatus, String createdAt) {
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }
    public String getAccountNumber() {
    return accountNumber;
}

public Double getBalance() {
    return balance;
}

public String getKycStatus() {
    return kycStatus;
}

public String getCreatedAt() {
    return createdAt;
}

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public void setAccountNumber(String accountNumber) {
    this.accountNumber = accountNumber;
}

public void setBalance(Double balance) {
    this.balance = balance;
}

public void setKycStatus(String kycStatus) {
    this.kycStatus = kycStatus;
}

public void setCreatedAt(String createdAt) {
    this.createdAt = createdAt;
}
}