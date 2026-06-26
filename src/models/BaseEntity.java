package models;

import java.time.LocalDateTime;

public abstract class BaseEntity {
    private String id;
    private LocalDateTime createdAt;

    // Constructor
    public BaseEntity(String id) {
        this.id = id;
        this.createdAt = LocalDateTime.now(); // Tự động lấy thời gian hệ thống lúc tạo
    }

    // Getters và Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}