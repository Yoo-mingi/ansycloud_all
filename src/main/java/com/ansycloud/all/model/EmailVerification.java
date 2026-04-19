package com.ansycloud.all.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "email_verifications")
public class EmailVerification {

    @Id
    private UUID id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String code;

    @Column(nullable = false)
    private LocalDateTime expiredAt;

    @Column(nullable = false)
    private boolean verified = false;

    protected EmailVerification() {}

    public EmailVerification(String email, String code) {
        this.id = UUID.randomUUID();
        this.email = email;
        this.code = code;
        this.expiredAt = LocalDateTime.now().plusMinutes(5);
        this.verified = false;
    }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(this.expiredAt);
    }

    public boolean isCodeMatch(String inputCode) {
        return this.code.equals(inputCode);
    }

    public void verify() {
        this.verified = true;
    }

    public boolean isVerified() { return verified; }
    public String getEmail() { return email; }
    public String getCode() { return code; }
}
