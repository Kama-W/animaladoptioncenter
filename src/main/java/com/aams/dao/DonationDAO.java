package com.aams.dao;

import com.aams.dao.util.DBConnection;
import com.aams.model.Donation;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DonationDAO {

    private static final String BASE_SELECT =
            "SELECT d.*, c.full_name AS customer_name, a.name AS animal_name " +
            "FROM donations d " +
            "JOIN customers c ON c.customer_id = d.customer_id " +
            "LEFT JOIN animals a ON a.animal_id = d.animal_id ";

    public int insert(Donation d) throws SQLException {
        String sql = "INSERT INTO donations (customer_id, animal_id, amount, message) " +
                     "VALUES (?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, d.getCustomerId());
            ps.setObject(2, d.getAnimalId(), Types.INTEGER);
            ps.setBigDecimal(3, d.getAmount());
            ps.setString(4, d.getMessage());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        }
        return -1;
    }

    public List<Donation> findByCustomer(int customerId) throws SQLException {
        String sql = BASE_SELECT + "WHERE d.customer_id = ? ORDER BY d.donated_at DESC";
        List<Donation> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    public List<Donation> findAll() throws SQLException {
        String sql = BASE_SELECT + "ORDER BY d.donated_at DESC";
        List<Donation> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    // ---------- Aggregates (used by Module 6) ----------

    public BigDecimal totalAll() throws SQLException {
        String sql = "SELECT COALESCE(SUM(amount),0) FROM donations";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getBigDecimal(1);
        }
        return BigDecimal.ZERO;
    }

    public BigDecimal totalForCustomer(int customerId) throws SQLException {
        String sql = "SELECT COALESCE(SUM(amount),0) FROM donations WHERE customer_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getBigDecimal(1);
            }
        }
        return BigDecimal.ZERO;
    }

    private Donation map(ResultSet rs) throws SQLException {
        Donation d = new Donation();
        d.setDonationId(rs.getInt("donation_id"));
        d.setCustomerId(rs.getInt("customer_id"));
        int aid = rs.getInt("animal_id");
        d.setAnimalId(rs.wasNull() ? null : aid);
        d.setAmount(rs.getBigDecimal("amount"));
        d.setMessage(rs.getString("message"));
        d.setDonatedAt(rs.getTimestamp("donated_at"));
        d.setCustomerName(rs.getString("customer_name"));
        d.setAnimalName(rs.getString("animal_name"));
        return d;
    }
}