package com.example.fraud;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class TransactionRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double amount;
    private double riskScore;
    private String decision;
    private LocalDateTime createdAt = LocalDateTime.now();

    protected TransactionRecord() {}

    public TransactionRecord(Double amount, double riskScore, String decision) {
        this.amount = amount;
        this.riskScore = riskScore;
        this.decision = decision;
    }

    public Long getId() { return id; }
    public Double getAmount() { return amount; }
    public double getRiskScore() { return riskScore; }
    public String getDecision() { return decision; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}