package com.servlet.spm.dao;

import com.servlet.spm.model.Comment;
import com.servlet.spm.util.DBUtil;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CommentDao {

    public int add(Comment comment) {
        String sql = "INSERT INTO comments (material_id, user_id, content, comment_time) " +
                "VALUES (?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn. prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt. setInt(1, comment.getMaterialId());
            stmt.setInt(2, comment.getUserId());
            stmt.setString(3, comment.getContent());
            stmt.setObject(4, comment.getCommentTime());
            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public List<Comment> findByMaterialId(int materialId) {
        List<Comment> comments = new ArrayList<>();
        String sql = "SELECT c.id, c.material_id, c.user_id, u.username, c.content, c.comment_time " +
                "FROM comments c LEFT JOIN users u ON c.user_id = u.id " +
                "WHERE c.material_id = ?  ORDER BY c.comment_time DESC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, materialId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                comments.add(new Comment(
                        rs.getInt("id"),
                        rs.getInt("material_id"),
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("content"),
                        rs. getObject("comment_time", LocalDateTime.class)
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return comments;
    }


    public Comment findById(int id) {
        String sql = "SELECT c.id, c.material_id, c.user_id, u.username, c.content, c.comment_time " +
                "FROM comments c LEFT JOIN users u ON c.user_id = u.id WHERE c.id = ?";
        try (Connection conn = DBUtil. getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Comment(
                        rs.getInt("id"),
                        rs.getInt("material_id"),
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs. getString("content"),
                        rs.getObject("comment_time", LocalDateTime.class)
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}