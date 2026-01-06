package com.servlet.spm.model;

import java.time.LocalDateTime;

public class HomeworkSubmission {
    private int id;
    private int homeworkId;
    private int studentId;
    private String filePath;
    private String content;
    private LocalDateTime submitTime;
    private Integer score;
    private String feedback;
    private String studentName;

    public HomeworkSubmission() {
    }

    public HomeworkSubmission(int id, int homeworkId, int studentId, String filePath, String content,
                              LocalDateTime submitTime, Integer score, String feedback, String studentName) {
        this.id = id;
        this.homeworkId = homeworkId;
        this. studentId = studentId;
        this.filePath = filePath;
        this.content = content;
        this.submitTime = submitTime;
        this.score = score;
        this.feedback = feedback;
        this.studentName = studentName;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getHomeworkId() {
        return homeworkId;
    }

    public void setHomeworkId(int homeworkId) {
        this.homeworkId = homeworkId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    // ⭐ 新增：content 的 getter 和 setter
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getSubmitTime() {
        return submitTime;
    }

    public void setSubmitTime(LocalDateTime submitTime) {
        this.submitTime = submitTime;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    @Override
    public String toString() {
        return "HomeworkSubmission{" +
                "id=" + id +
                ", homeworkId=" + homeworkId +
                ", studentId=" + studentId +
                ", filePath='" + filePath + '\'' +
                ", content='" + content + '\'' +
                ", submitTime=" + submitTime +
                ", score=" + score +
                ", feedback='" + feedback + '\'' +
                ", studentName='" + studentName + '\'' +
                '}';
    }
}