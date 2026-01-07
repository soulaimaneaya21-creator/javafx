package com.gymsystem.dao.impl;

import com.gymsystem.dao.base.BaseDAO;
import com.gymsystem.models.Payment;
import com.gymsystem.utils.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PaymentDAO implements BaseDAO<Payment, Integer> {

    @Override
    public Payment save(Payment payment) throws SQLException {
        String sql = "INSERT INTO payments (member_id, amount, date, due_date) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, payment.getMemberId());
            stmt.setDouble(2, payment.getAmount());
            stmt.setDate(3, Date.valueOf(payment.getDate()));
            stmt.setDate(4, Date.valueOf(payment.getDueDate()));

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    payment.setPaymentId(rs.getInt(1)); // Met à jour l'ID généré
                    return payment;
                }
            }
        }
        return null;
    }

    @Override
    public Payment update(Payment payment) throws SQLException {
        String sql = "UPDATE payments SET member_id=?, amount=?, date=?, due_date=? WHERE payment_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, payment.getMemberId());
            stmt.setDouble(2, payment.getAmount());
            stmt.setDate(3, Date.valueOf(payment.getDate()));
            stmt.setDate(4, Date.valueOf(payment.getDueDate()));
            stmt.setInt(5, payment.getPaymentId());

            stmt.executeUpdate();
        }
        return payment;
    }

    @Override
    public boolean delete(Integer id) throws SQLException {
        String sql = "DELETE FROM payments WHERE payment_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public Optional<Payment> findById(Integer id) throws SQLException {
        String sql = "SELECT payment_id, member_id, amount, date, due_date FROM payments WHERE payment_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Payment payment = new Payment(
                            rs.getInt("payment_id"),
                            rs.getInt("member_id"),
                            rs.getDouble("amount"),
                            rs.getDate("date").toLocalDate(),
                            rs.getDate("due_date").toLocalDate()
                    );
                    return Optional.of(payment);
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Payment> findAll() throws SQLException {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT payment_id, member_id, amount, date, due_date FROM payments";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                payments.add(new Payment(
                        rs.getInt("payment_id"),
                        rs.getInt("member_id"),
                        rs.getDouble("amount"),
                        rs.getDate("date").toLocalDate(),
                        rs.getDate("due_date").toLocalDate()
                ));
            }
        }
        return payments;
    }

    @Override
    public long count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM payments";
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