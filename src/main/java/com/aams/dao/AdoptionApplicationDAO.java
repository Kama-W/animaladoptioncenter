package com.aams.dao;

import com.aams.dao.util.DBConnection;
import com.aams.model.AdoptionApplication;
import com.aams.model.enums.ApplicationStatus;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdoptionApplicationDAO {

    private static final String BASE_SELECT =
            "SELECT a.*, c.full_name AS customer_name, an.name AS animal_name " +
            "FROM adoption_applications a " +
            "JOIN customers c ON c.customer_id = a.customer_id " +
            "JOIN animals an ON an.animal_id = a.animal_id ";

    public int insert(AdoptionApplication app) throws SQLException {
        String sql = "INSERT INTO adoption_applications " +
                     "(customer_id, animal_id, message, status) VALUES (?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, app.getCustomerId());
            ps.setInt(2, app.getAnimalId());
            ps.setString(3, app.getMessage());
            ps.setString(4, app.getStatus().name());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        }
        return -1;
    }

    public AdoptionApplication findById(int id) throws SQLException {
        String sql = BASE_SELECT + "WHERE a.application_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public boolean existsOpenForCustomerAndAnimal(int customerId, int animalId) throws SQLException {
        String sql = "SELECT 1 FROM adoption_applications " +
                     "WHERE customer_id = ? AND animal_id = ? " +
                     "AND status IN ('SUBMITTED','UNDER_REVIEW')";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            ps.setInt(2, animalId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean hasOpenApplicationForAnimal(int animalId) throws SQLException {
        String sql = "SELECT 1 FROM adoption_applications " +
                     "WHERE animal_id = ? AND status IN ('SUBMITTED','UNDER_REVIEW')";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, animalId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public List<AdoptionApplication> findByCustomer(int customerId) throws SQLException {
        String sql = BASE_SELECT + "WHERE a.customer_id = ? ORDER BY a.created_at DESC";
        List<AdoptionApplication> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    public List<AdoptionApplication> findAll(ApplicationStatus statusFilter) throws SQLException {
        String sql = BASE_SELECT +
                (statusFilter == null ? "" : "WHERE a.status = ? ") +
                "ORDER BY a.created_at DESC";
        List<AdoptionApplication> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            if (statusFilter != null) ps.setString(1, statusFilter.name());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    public boolean updateStatus(int applicationId, ApplicationStatus newStatus,
                                Integer reviewedByAdminId, String decisionNotes)
            throws SQLException {
        String sql = "UPDATE adoption_applications " +
                     "SET status = ?, reviewed_by = ?, reviewed_at = CURRENT_TIMESTAMP, decision_notes = ? " +
                     "WHERE application_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, newStatus.name());
            ps.setObject(2, reviewedByAdminId, Types.INTEGER);
            ps.setString(3, decisionNotes);
            ps.setInt(4, applicationId);
            return ps.executeUpdate() > 0;
        }
    }

    // ---------- Aggregates for Module 6 ----------

    /** Approved applications whose reviewed_at falls within the last N days. */
    public int countApprovedSinceDays(int days) throws SQLException {
        String sql = "SELECT COUNT(*) FROM adoption_applications " +
                     "WHERE status = 'APPROVED' " +
                     "AND reviewed_at >= DATE_SUB(NOW(), INTERVAL ? DAY)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, days);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return 0;
    }

    /** Count of applications by status. status IN ('SUBMITTED','UNDER_REVIEW') counts as pending. */
    public int countByStatus(ApplicationStatus status) throws SQLException {
        String sql = "SELECT COUNT(*) FROM adoption_applications WHERE status = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, status.name());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return 0;
    }

    /** Pending = SUBMITTED + UNDER_REVIEW combined. */
    public int countPending() throws SQLException {
        String sql = "SELECT COUNT(*) FROM adoption_applications " +
                     "WHERE status IN ('SUBMITTED','UNDER_REVIEW')";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    private AdoptionApplication map(ResultSet rs) throws SQLException {
        AdoptionApplication a = new AdoptionApplication();
        a.setApplicationId(rs.getInt("application_id"));
        a.setCustomerId(rs.getInt("customer_id"));
        a.setAnimalId(rs.getInt("animal_id"));
        a.setMessage(rs.getString("message"));
        a.setStatus(ApplicationStatus.valueOf(rs.getString("status")));
        int rb = rs.getInt("reviewed_by");
        a.setReviewedBy(rs.wasNull() ? null : rb);
        a.setReviewedAt(rs.getTimestamp("reviewed_at"));
        a.setDecisionNotes(rs.getString("decision_notes"));
        a.setCreatedAt(rs.getTimestamp("created_at"));
        a.setUpdatedAt(rs.getTimestamp("updated_at"));
        a.setCustomerName(rs.getString("customer_name"));
        a.setAnimalName(rs.getString("animal_name"));
        return a;
    }
}