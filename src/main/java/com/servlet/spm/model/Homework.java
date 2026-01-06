package com.servlet.spm.model;

import java.time.LocalDateTime;

public class Homework {
    private int id;
    private String title;
    private String description;
    private String filePath;
    private int teacherId;
    private String teacherName;
    private LocalDateTime publishTime;
    private LocalDateTime updatedAt;

    public Homework() {
    }

    public Homework(int id, String title, String description, String filePath, int teacherId,
                    String teacherName, LocalDateTime publishTime, LocalDateTime updatedAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.filePath = filePath;
        this.teacherId = teacherId;
        this.teacherName = teacherName;
        this.publishTime = publishTime;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public int getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(int teacherId) {
        this.teacherId = teacherId;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public LocalDateTime getPublishTime() {
        return publishTime;
    }

    public void setPublishTime(LocalDateTime publishTime) {
        this.publishTime = publishTime;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}