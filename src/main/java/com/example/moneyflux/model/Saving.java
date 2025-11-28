package com.example.moneyflux.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "saving_history")
public class Saving {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double amount;
    private String source;
    private LocalDate date;

    public Saving() {}

    public Saving(double amount, String source, LocalDate date) {
        this.amount = amount;
        this.source = source;
        this.date = date;
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}
