package com.servlet.spm.dao;

import com.servlet.spm.model.Material;
import com.servlet.spm.util.DBUtil;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MaterialDao {

    public int add(Material material) {
        String sql = "INSERT INTO materials (title, description, file_path, file_type, uploader_id, upload_time) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn. prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt. setString(1, material.getTitle());
            stmt.setString(2, material.getDescription());
            stmt.setString(3, material.getFilePath());
            stmt.setString(4, material.getFileType());
            stmt.setInt(5, material.getUploaderId());
            stmt.setObject(6, material.getUploadTime());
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
        String sql = "DELETE FROM materials WHERE id = ?";
        try (Connection conn = DBUtil. getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int result = stmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Material material) {
        String sql = "UPDATE materials SET title = ?, description = ?, file_path = ?, file_type = ?, updated_at = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, material.getTitle());
            stmt.setString(2, material.getDescription());
            stmt.setString(3, material.getFilePath());
            stmt.setString(4, material.getFileType());
            stmt.setObject(5, LocalDateTime.now());
            stmt.setInt(6, material.getId());
            int result = stmt. executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Material findById(int id) {
        String sql = "SELECT m.id, m.title, m.description, m.file_path, m.file_type, m.uploader_id, " +
                "u.username, m.upload_time, m.updated_at FROM materials m " +
                "LEFT JOIN users u ON m.uploader_id = u.id WHERE m.id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn. prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Material(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("file_path"),
                        rs. getString("file_type"),
                        rs.getInt("uploader_id"),
                        rs. getString("username"),
                        rs.getObject("upload_time", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class)
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Material> findAll() {
        List<Material> materials = new ArrayList<>();
        String sql = "SELECT m.id, m.title, m.description, m.file_path, m.file_type, m.uploader_id, " +
                "u.username, m.upload_time, m.updated_at FROM materials m " +
                "LEFT JOIN users u ON m.uploader_id = u. id ORDER BY m.upload_time DESC";
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt. executeQuery(sql);
            while (rs.next()) {
                materials.add(new Material(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs. getString("file_path"),
                        rs.getString("file_type"),
                        rs.getInt("uploader_id"),
                        rs.getString("username"),
                        rs.getObject("upload_time", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class)
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return materials;
    }

    public List<Material> findByType(String fileType) {
        List<Material> materials = new ArrayList<>();
        String sql = "SELECT m.id, m.title, m.description, m.file_path, m.file_type, m.uploader_id, " +
                "u.username, m.upload_time, m.updated_at FROM materials m " +
                "LEFT JOIN users u ON m.uploader_id = u.id WHERE m.file_type = ? ORDER BY m.upload_time DESC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, fileType);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                materials.add(new Material(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("file_path"),
                        rs.getString("file_type"),
                        rs.getInt("uploader_id"),
                        rs.getString("username"),
                        rs.getObject("upload_time", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class)
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return materials;
    }


    public List<Material> findByUploaderId(int uploaderId) {
        List<Material> materials = new ArrayList<>();
        String sql = "SELECT m.id, m.title, m.description, m.file_path, m.file_type, m.uploader_id, " +
                "u.username, m.upload_time, m. updated_at FROM materials m " +
                "LEFT JOIN users u ON m.uploader_id = u.id WHERE m.uploader_id = ? ORDER BY m.upload_time DESC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, uploaderId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                materials.add(new Material(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("file_path"),
                        rs.getString("file_type"),
                        rs.getInt("uploader_id"),
                        rs.getString("username"),
                        rs.getObject("upload_time", LocalDateTime.class),
                        rs. getObject("updated_at", LocalDateTime.class)
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return materials;
    }
}