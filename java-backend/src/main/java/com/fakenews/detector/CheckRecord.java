package com.fakenews.detector;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CheckRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 10000)
    private String text;

    private String label;
    private double confidence;
    private LocalDateTime checkedAt;

    public CheckRecord() {}

    public CheckRecord(String text, String label, double confidence) {
        this.text = text;
        this.label = label;
        this.confidence = confidence;
        this.checkedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getText() { return text; }
    public String getLabel() { return label; }
    public double getConfidence() { return confidence; }
    public LocalDateTime getCheckedAt() { return checkedAt; }
}