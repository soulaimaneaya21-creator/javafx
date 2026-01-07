// src/main/java/com/gymsystem/dao/impl/CoachDAO.java
package com.gymsystem.dao.impl;

import com.gymsystem.dao.base.BaseDAO;
import com.gymsystem.models.Coach;
import com.gymsystem.utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CoachDAO implements BaseDAO<Coach, Integer> {

    @Override
    public Coach save(Coach coach) throws SQLException {
        String sql = "INSERT INTO coaches (name, address, phone_number, gender, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, coach.getName());
            stmt.setString(2, coach.getAddress());
            stmt.setString(3, coach.getPhoneNumber());
            stmt.setString(4, coach.getGender());
            stmt.setString(5, coach.getStatus());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return new Coach(
                            rs.getInt(1), // La clé générée est 'coach_id'
                            coach.getName(),
                            coach.getAddress(),
                            coach.getPhoneNumber(),
                            coach.getGender(),
                            coach.getStatus()
                    );
                }
            }
        }
        return null;
    }

    @Override
    public Coach update(Coach coach) throws SQLException {
        String sql = "UPDATE coaches SET name=?, address=?, phone_number=?, gender=?, status=? WHERE coach_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, coach.getName());
            stmt.setString(2, coach.getAddress());
            stmt.setString(3, coach.getPhoneNumber());
            stmt.setString(4, coach.getGender());
            stmt.setString(5, coach.getStatus());
            stmt.setInt(6, coach.getId()); // getId() correspond à 'coach_id'

            stmt.executeUpdate();
        }
        return coach;
    }

    @Override
    public boolean delete(Integer id) throws SQLException {
        String sql = "DELETE FROM coaches WHERE coach_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public Optional<Coach> findById(Integer id) throws SQLException {
        String sql = "SELECT coach_id AS id, name, address, phone_number, gender, status FROM coaches WHERE coach_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Coach coach = new Coach(
                            rs.getInt("id"), // Utilise l'alias 'id'
                            rs.getString("name"),
                            rs.getString("address"),
                            rs.getString("phone_number"),
                            rs.getString("gender"),
                            rs.getString("status")
                    );
                    return Optional.of(coach);
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Coach> findAll() throws SQLException {
        List<Coach> coaches = new ArrayList<>();
        String sql = "SELECT coach_id AS id, name, address, phone_number, gender, status FROM coaches";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                coaches.add(new Coach(
                        rs.getInt("id"), // Utilise l'alias 'id'
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("phone_number"),
                        rs.getString("gender"),
                        rs.getString("status")
                ));
            }
        }
        return coaches;
    }

    @Override
    public long count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM coaches";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getLong(1);
            }
        }
        return 0;
    }
}