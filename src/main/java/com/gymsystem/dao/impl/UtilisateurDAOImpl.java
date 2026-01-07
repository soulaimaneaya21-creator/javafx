package com.gymsystem.dao.impl;

import com.gymsystem.dao.UtilisateurDAO;
import com.gymsystem.models.User;
import com.gymsystem.config.DatabaseConfig;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UtilisateurDAOImpl implements UtilisateurDAO {

    @Override
    public User save(User entity) throws SQLException {
        String sql = "INSERT INTO users (email, password, first_login) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, entity.getEmail());
            stmt.setString(2, entity.getPasswordHash()); // Utilisez getPasswordHash() au lieu de getMotDePasse()
            stmt.setBoolean(3, entity.isFirstLogin());  // Utilisez isFirstLogin() au lieu de isPremierConnexion()
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                entity.setUserId(rs.getInt(1)); // Utilisez setUserId() au lieu de setId()
            }
        }
        return entity;
    }

    @Override
    public User update(User entity) throws SQLException  {
        String sql = "UPDATE users SET email=?, password=?, first_login=? WHERE id=?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, entity.getEmail());
            stmt.setString(2, entity.getPasswordHash());
            stmt.setBoolean(3, entity.isFirstLogin());
            stmt.setInt(4, entity.getUserId());
            stmt.executeUpdate();
        }
        return entity;
    }

    @Override

    public boolean delete(Integer id) throws SQLException {
        String sql = "DELETE FROM users WHERE id=?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public Optional<User> findById(Integer id) throws SQLException  {
        String sql = "SELECT * FROM users WHERE id=?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return Optional.of(mapResultSetToUser(rs));
            }
        }
        return Optional.empty();
    }

    @Override
    public List<User> findAll() throws SQLException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                users.add(mapResultSetToUser(rs));
            }
        }
        return users;
    }

    @Override
    public long count() throws SQLException  {
        String sql = "SELECT COUNT(*) AS total FROM users";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getLong("total");
            }
        }
        return 0;
    }

    @Override
    public User findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM users WHERE email=?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToUser(rs);
            }
        }
        return null;
    }

    @Override
    public void updateMotDePasse(String email, String nouveauMotDePasse) throws SQLException  {
        String sql = "UPDATE users SET password=?, first_login=0 WHERE email=?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, User.hashPassword(nouveauMotDePasse)); // Hash le nouveau mot de passe
            stmt.setString(2, email);
            stmt.executeUpdate();
        }
    }

    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        User user = new User(
                rs.getInt("id"),
                rs.getString("email"),
                rs.getString("password"),
                rs.getBoolean("first_login"),
                rs.getTimestamp("created_at").toLocalDateTime()
        );
        return user;
    }
}