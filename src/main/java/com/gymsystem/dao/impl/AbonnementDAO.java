package com.gymsystem.dao.impl;

import com.gymsystem.dao.base.BaseDAO;
import com.gymsystem.models.Abonnement;
import com.gymsystem.utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AbonnementDAO implements BaseDAO<Abonnement, Integer> {

    @Override
    public Abonnement save(Abonnement abonnement) throws SQLException {
        String sql = "INSERT INTO subscriptions (member_id, date_debut, date_fin) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, abonnement.getMemberId());
            stmt.setDate(2, Date.valueOf(abonnement.getDateDebut()));
            stmt.setDate(3, Date.valueOf(abonnement.getDateFin()));

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    abonnement.setSubscriptionId(rs.getInt(1)); // id généré → stocké dans subscriptionId
                    return abonnement;
                }
            }
        }
        return null;
    }

    @Override
    public Abonnement update(Abonnement abonnement) throws SQLException {
        String sql = "UPDATE subscriptions SET member_id=?, date_debut=?, date_fin=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, abonnement.getMemberId());
            stmt.setDate(2, Date.valueOf(abonnement.getDateDebut()));
            stmt.setDate(3, Date.valueOf(abonnement.getDateFin()));
            stmt.setInt(4, abonnement.getSubscriptionId()); // Utilise subscriptionId comme id

            stmt.executeUpdate();
        }
        return abonnement;
    }

    @Override
    public boolean delete(Integer id) throws SQLException {
        String sql = "DELETE FROM subscriptions WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public Optional<Abonnement> findById(Integer id) throws SQLException {
        String sql = "SELECT id, member_id, date_debut, date_fin FROM subscriptions WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Abonnement abonnement = new Abonnement(
                            rs.getInt("id"),
                            rs.getInt("member_id"),
                            rs.getDate("date_debut").toLocalDate(),
                            rs.getDate("date_fin").toLocalDate()
                    );
                    return Optional.of(abonnement);
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Abonnement> findAll() throws SQLException {
        List<Abonnement> abonnements = new ArrayList<>();
        String sql = "SELECT id, member_id, date_debut, date_fin FROM subscriptions";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                abonnements.add(new Abonnement(
                        rs.getInt("id"),
                        rs.getInt("member_id"),
                        rs.getDate("date_debut").toLocalDate(),
                        rs.getDate("date_fin").toLocalDate()
                ));
            }
        }
        return abonnements;
    }

    @Override
    public long count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM subscriptions";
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