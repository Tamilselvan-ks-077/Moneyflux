package com.example.moneyflux.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "saving_history")
public class SavingHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long savingId;
    private Double amount;
    private String description;
    private LocalDate date;
    private String operation;
    private LocalDateTime operationTime = LocalDateTime.now();

    // Default constructor
    public SavingHistory() {}

    // Parameterized constructor
    public SavingHistory(Long savingId, Double amount, String description, LocalDate date, String operation) {
        this.savingId = savingId;
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.operation = operation;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public Long getSavingId() {
        return savingId;
    }

    public void setSavingId(Long savingId) {
        this.savingId = savingId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public LocalDateTime getOperationTime() {
        return operationTime;
    }

    public void setOperationTime(LocalDateTime operationTime) {
        this.operationTime = operationTime;
    }
}
