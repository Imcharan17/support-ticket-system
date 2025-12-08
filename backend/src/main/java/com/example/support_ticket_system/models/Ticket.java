package com.example.support_ticket_system.models;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String category;
    private String priority;

    private String status; // OPEN, IN_PROGRESS, RESOLVED, CLOSED

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // 🔥 Required fields (MISSING in your model earlier)
    private String assignedTo;       // admin email
    private String lastUpdatedBy;    // who updated
    private LocalDateTime lastUpdatedAt;
    
    @Column(columnDefinition = "TEXT")
    private String updateMessage;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Ticket() {}

    // ---- Getters & Setters ----

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String t) { this.title = t; }

    public String getDescription() { return description; }
    public void setDescription(String d) { this.description = d; }

    public String getCategory() { return category; }
    public void setCategory(String c) { this.category = c; }

    public String getPriority() { return priority; }
    public void setPriority(String p) { this.priority = p; }

    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime c) { this.createdAt = c; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime u) { this.updatedAt = u; }

    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String a) { this.assignedTo = a; }

    public String getLastUpdatedBy() { return lastUpdatedBy; }
    public void setLastUpdatedBy(String lub) { this.lastUpdatedBy = lub; }

    public LocalDateTime getLastUpdatedAt() { return lastUpdatedAt; }
    public void setLastUpdatedAt(LocalDateTime lua) { this.lastUpdatedAt = lua; }

    public String getUpdateMessage() { return updateMessage; }
    public void setUpdateMessage(String msg) { this.updateMessage = msg; }

    public User getUser() { return user; }
    public void setUser(User u) { this.user = u; }
}
