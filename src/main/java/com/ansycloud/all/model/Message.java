package com.ansycloud.all.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid", updatable = false, nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conversation_id", nullable = false)
    private Conversation conversation;

    @Column(nullable = false)
    private String role; // "user" | "assistant"

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column(name = "output_json", columnDefinition = "TEXT")
    private String outputJson;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // 기본 생성자 (JPA 필수)
    protected Message() {}

    // 생성자
    public Message(Conversation conversation, String role, String content) {
        this.conversation = conversation;
        this.role = role;
        this.content = content;
    }

    // Getter
    public UUID getId() { return id; }
    public Conversation getConversation() { return conversation; }
    public String getRole() { return role; }
    public String getContent() { return content; }
    public String getOutputJson() { return outputJson; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // Setter
    public void setConversation(Conversation conversation) { this.conversation = conversation; }
    public void setRole(String role) { this.role = role; }
    public void setContent(String content) { this.content = content; }
    public void setOutputJson(String outputJson) { this.outputJson = outputJson; }
}