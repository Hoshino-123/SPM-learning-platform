package com. servlet.spm.dao;

import com.servlet.spm. model.HomeworkSubmission;
import com.servlet.spm.util.DBUtil;

import java.sql.*;
import java.time.LocalDateTime;
import java. util.ArrayList;
import java. util.List;

public class SubmissionDao {

    public int add(HomeworkSubmission submission) throws SQLException {
        String sql = "INSERT INTO homework_submissions (homework_id, student_id, file_path, content, submit_time) " +
                "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, submission.  getHomeworkId());
            pstmt.setInt(2, submission.getStudentId());
            pstmt.setString(3, submission.getFilePath());
            pstmt.setString(4, submission.  getContent());
            pstmt.setObject(5, submission.getSubmitTime());
            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return -1;
    }

    public void update(HomeworkSubmission submission) throws SQLException {
        String sql = "UPDATE homework_submissions SET content = ?, file_path = ?, submit_time = ? " +
                "WHERE id = ?";
        try (Connection conn = DBUtil. getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, submission.getContent());
            pstmt.setString(2, submission.getFilePath());
            pstmt.setObject(3, submission.getSubmitTime());
            pstmt.setInt(4, submission.getId());
            pstmt.executeUpdate();
            System.out.println("✅ 提交已更新，ID：" + submission.getId());
        }
    }

    public void gradeSubmission(int submissionId, int score, String feedback) throws SQLException {
        String sql = "UPDATE homework_submissions SET score = ?, feedback = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, score);
            pstmt.setString(2, feedback);
            pstmt.setInt(3, submissionId);
            pstmt.executeUpdate();
            System.out.println("✅ 作业批改完成，ID：" + submissionId + "，分数：" + score);
        }
    }

    public HomeworkSubmission findById(int id) throws SQLException {
        String sql = "SELECT s.id, s.homework_id, s.student_id, s.file_path, s.content, s.submit_time, " +
                "s.score, s.feedback, u.username FROM homework_submissions s " +
                "JOIN users u ON s.student_id = u.id WHERE s.id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    HomeworkSubmission submission = new HomeworkSubmission();
                    submission. setId(rs.getInt("id"));
                    submission.setHomeworkId(rs.getInt("homework_id"));
                    submission.setStudentId(rs.getInt("student_id"));
                    submission.setFilePath(rs.getString("file_path"));
                    submission.setContent(rs.getString("content"));  // ⭐ 新增：获取内容
                    submission. setSubmitTime(rs.getTimestamp("submit_time").toLocalDateTime());
                    submission.setScore(rs.getObject("score") != null ? rs.getInt("score") : null);
                    submission.setFeedback(rs.getString("feedback"));
                    submission.setStudentName(rs.getString("username"));
                    return submission;
                }
            }
        }
        return null;
    }

    public HomeworkSubmission findByHomeworkAndStudent(int homeworkId, int studentId) throws SQLException {
        String sql = "SELECT s.id, s.homework_id, s.student_id, s.file_path, s.content, s.submit_time, " +
                "s.score, s. feedback, u.username FROM homework_submissions s " +
                "JOIN users u ON s.student_id = u.id WHERE s.homework_id = ? AND s.student_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, homeworkId);
            pstmt.setInt(2, studentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    HomeworkSubmission submission = new HomeworkSubmission();
                    submission.setId(rs.getInt("id"));
                    submission.setHomeworkId(rs.getInt("homework_id"));
                    submission. setStudentId(rs.getInt("student_id"));
                    submission.setFilePath(rs.getString("file_path"));
                    submission.setContent(rs.getString("content"));  // ⭐ 新增：获取内容
                    submission.setSubmitTime(rs. getTimestamp("submit_time").toLocalDateTime());
                    submission.setScore(rs.getObject("score") != null ? rs.getInt("score") : null);
                    submission.setFeedback(rs.getString("feedback"));
                    submission.setStudentName(rs.getString("username"));
                    return submission;
                }
            }
        }
        return null;
    }

    public List<HomeworkSubmission> findByHomeworkId(int homeworkId) throws SQLException {
        List<HomeworkSubmission> submissions = new ArrayList<>();
        String sql = "SELECT s.id, s. homework_id, s.student_id, s.file_path, s.content, s.submit_time, " +
                "s.score, s.feedback, u.username FROM homework_submissions s " +
                "JOIN users u ON s.student_id = u. id WHERE s.homework_id = ?  ORDER BY s.submit_time DESC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn. prepareStatement(sql)) {
            pstmt.setInt(1, homeworkId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    HomeworkSubmission submission = new HomeworkSubmission();
                    submission.setId(rs. getInt("id"));
                    submission.setHomeworkId(rs.getInt("homework_id"));
                    submission.setStudentId(rs.getInt("student_id"));
                    submission. setFilePath(rs.getString("file_path"));
                    submission.setContent(rs.getString("content"));  // ⭐ 新增：获取内容
                    submission.setSubmitTime(rs.getTimestamp("submit_time").toLocalDateTime());
                    submission.setScore(rs.getObject("score") != null ? rs.getInt("score") : null);
                    submission.setFeedback(rs.getString("feedback"));
                    submission.setStudentName(rs.getString("username"));
                    submissions.add(submission);
                }
            }
        }
        return submissions;
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM homework_submissions WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("✅ 提交已删除，ID：" + id);
        }
    }
}