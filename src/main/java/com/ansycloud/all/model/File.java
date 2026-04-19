package com.ansycloud.all.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "files")
public class File {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid", updatable = false, nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "message_id", nullable = false)
    private Message message;

    private String filename;

    @Column(name = "file_path")
    private String filePath;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // 기본 생성자 (JPA 필수)
    protected File() {}

    // 생성자
    public File(Message message, String filename, String filePath) {
        this.message = message;
        this.filename = filename;
        this.filePath = filePath;
    }

    // Getter
    public UUID getId() { return id; }
    public Message getMessage() { return message; }
    public String getFilename() { return filename; }
    public String getFilePath() { return filePath; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // Setter
    public void setMessage(Message message) { this.message = message; }
    public void setFilename(String filename) { this.filename = filename; }
    public void setFilePath(String filePath) { this.filePath = filePath; }
}