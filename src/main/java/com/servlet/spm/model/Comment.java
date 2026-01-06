package com.servlet.spm.model;

import java.time.LocalDateTime;

public class Comment {
    private int id;
    private int materialId;
    private int userId;
    private String userName;
    private String content;
    private LocalDateTime commentTime;

    public Comment() {
    }

    public Comment(int id, int materialId, int userId, String userName, String content, LocalDateTime commentTime) {
        this.id = id;
        this.materialId = materialId;
        this.userId = userId;
        this.userName = userName;
        this.content = content;
        this.commentTime = commentTime;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMaterialId() {
        return materialId;
    }

    public void setMaterialId(int materialId) {
        this.materialId = materialId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCommentTime() {
        return commentTime;
    }

    public void setCommentTime(LocalDateTime commentTime) {
        this.commentTime = commentTime;
    }
}