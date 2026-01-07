package com.gymsystem.dao.impl;

import com.gymsystem.dao.base.BaseDAO;
import com.gymsystem.models.Membre;
import com.gymsystem.utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MembreDAO implements BaseDAO<Membre, Integer> {

    @Override
    public Membre save(Membre membre) throws SQLException {
        String sql = "INSERT INTO members (name, address, phone_number, gender, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, membre.getName());
            stmt.setString(2, membre.getAddress());
            stmt.setString(3, membre.getPhoneNumber());
            stmt.setString(4, membre.getGender());
            stmt.setString(5, membre.getStatus());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return new Membre(
                            rs.getInt(1), // La clé générée est member_id
                            membre.getName(),
                            membre.getAddress(),
                            membre.getPhoneNumber(),
                            membre.getGender(),
                            membre.getStatus()
                    );
                }
            }
        }
        return null;
    }

    @Override
    public Membre update(Membre membre) throws SQLException {
        String sql = "UPDATE members SET name=?, address=?, phone_number=?, gender=?, status=? WHERE member_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, membre.getName());
            stmt.setString(2, membre.getAddress());
            stmt.setString(3, membre.getPhoneNumber());
            stmt.setString(4, membre.getGender());
            stmt.setString(5, membre.getStatus());
            stmt.setInt(6, membre.getId()); // Ici, getId() correspond à member_id

            stmt.executeUpdate();
        }
        return membre;
    }

    @Override
    public boolean delete(Integer id) throws SQLException {
        String sql = "DELETE FROM members WHERE member_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public Optional<Membre> findById(Integer id) throws SQLException {
        String sql = "SELECT member_id, name, address, phone_number, gender, status FROM members WHERE member_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Membre membre = new Membre(
                            rs.getInt("member_id"),     // ✅ ici
                            rs.getString("name"),
                            rs.getString("address"),
                            rs.getString("phone_number"),
                            rs.getString("gender"),
                            rs.getString("status")
                    );
                    return Optional.of(membre);
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Membre> findAll() throws SQLException {
        List<Membre> membres = new ArrayList<>();
        String sql = "SELECT member_id, name, address, phone_number, gender, status FROM members";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                membres.add(new Membre(
                        rs.getInt("member_id"),        // ✅ ici
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("phone_number"),
                        rs.getString("gender"),
                        rs.getString("status")
                ));
            }
        }
        return membres;
    }

    @Override
    public long count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM members";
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