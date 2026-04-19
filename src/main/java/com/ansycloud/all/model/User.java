package com.ansycloud.all.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid", updatable = false, nullable = false)
    private UUID id;

    @Column(unique = true, nullable = false)
    private String email;

    private String pwd;
    private String role = "user";

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // 기본 생성자 (JPA 필수)
    protected User() {}

    // 생성자
    public User(String email, String pwd, String role) {
        this.email = email;
        this.pwd = pwd;
        this.role = role;
    }

    // Getter
    public UUID getId() { return id; }
    public String getEmail() { return email; }
    public String getPwd() { return pwd; }
    public String getRole() { return role; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // Setter
    public void setEmail(String email) { this.email = email; }
    public void setPwd(String pwd) { this.pwd = pwd; }
    public void setRole(String role) { this.role = role; }
}