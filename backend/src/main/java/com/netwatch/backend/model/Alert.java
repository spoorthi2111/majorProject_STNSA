package com.netwatch.backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Alert {
    public enum Severity { CRITICAL, HIGH, MEDIUM, LOW }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Severity severity;

    private String description;
    private String source;
    private LocalDateTime timestamp;

    public Alert() {
        this.timestamp = LocalDateTime.now();
    }

    public Alert(Severity severity, String description, String source) {
        this();
        this.severity = severity;
        this.description = description;
        this.source = source;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Severity getSeverity() { return severity; }
    public void setSeverity(Severity severity) { this.severity = severity; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}