package com.servlet.spm.dao;

import com.servlet.spm.model.Homework;
import com.servlet.spm.util.DBUtil;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class HomeworkDao {


    public int add(Homework homework) {
        String sql = "INSERT INTO homeworks (title, description, file_path, teacher_id, publish_time) " +
                "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt. setString(1, homework.getTitle());
            stmt.setString(2, homework.getDescription());
            stmt.setString(3, homework.getFilePath());
            stmt.setInt(4, homework.getTeacherId());
            stmt.setObject(5, homework.getPublishTime());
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

    public boolean delete(int id) {
        String sql = "DELETE FROM homeworks WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt. setInt(1, id);
            int result = stmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Homework homework) {
        String sql = "UPDATE homeworks SET title = ?, description = ?, file_path = ?, updated_at = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, homework.getTitle());
            stmt.setString(2, homework.getDescription());
            stmt.setString(3, homework. getFilePath());
            stmt.setObject(4, LocalDateTime.now());
            stmt.setInt(5, homework.getId());
            int result = stmt. executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Homework findById(int id) {
        String sql = "SELECT h.id, h.title, h.description, h.file_path, h.teacher_id, u.username, " +
                "h.publish_time, h.updated_at FROM homeworks h " +
                "LEFT JOIN users u ON h.teacher_id = u. id WHERE h.id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt. executeQuery();
            if (rs.next()) {
                return new Homework(
                        rs. getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("file_path"),
                        rs.getInt("teacher_id"),
                        rs.getString("username"),
                        rs.getObject("publish_time", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class)
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Homework> findAll() {
        List<Homework> homeworks = new ArrayList<>();
        String sql = "SELECT h.id, h.title, h.description, h.file_path, h.teacher_id, u.username, " +
                "h.publish_time, h.updated_at FROM homeworks h " +
                "LEFT JOIN users u ON h.teacher_id = u.id ORDER BY h. publish_time DESC";
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt. executeQuery(sql);
            while (rs.next()) {
                homeworks.add(new Homework(
                        rs.getInt("id"),
                        rs. getString("title"),
                        rs.getString("description"),
                        rs.getString("file_path"),
                        rs.getInt("teacher_id"),
                        rs.getString("username"),
                        rs.getObject("publish_time", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class)
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return homeworks;
    }

    public List<Homework> findByTeacherId(int teacherId) {
        List<Homework> homeworks = new ArrayList<>();
        String sql = "SELECT h.id, h.title, h.description, h.file_path, h.teacher_id, u.username, " +
                "h.publish_time, h.updated_at FROM homeworks h " +
                "LEFT JOIN users u ON h.teacher_id = u.id WHERE h.teacher_id = ? ORDER BY h.publish_time DESC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt. setInt(1, teacherId);
            ResultSet rs = stmt. executeQuery();
            while (rs.next()) {
                homeworks.add(new Homework(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs. getString("file_path"),
                        rs.getInt("teacher_id"),
                        rs.getString("username"),
                        rs. getObject("publish_time", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class)
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return homeworks;
    }
}