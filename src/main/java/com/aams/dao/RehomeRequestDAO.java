package com.aams.dao;

import com.aams.dao.util.DBConnection;
import com.aams.model.RehomeRequest;
import com.aams.model.enums.Gender;
import com.aams.model.enums.RequestStatus;
import com.aams.model.enums.Species;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RehomeRequestDAO {

    private static final String BASE_SELECT =
            "SELECT r.*, c.full_name AS customer_name " +
            "FROM rehome_requests r " +
            "JOIN customers c ON c.customer_id = r.customer_id ";

    public int insert(RehomeRequest r) throws SQLException {
        String sql = "INSERT INTO rehome_requests " +
                     "(customer_id, name, species, breed, gender, age_months, color, " +
                     "description, reason, image_url, status) " +
                     "VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, r.getCustomerId());
            ps.setString(2, r.getName());
            ps.setString(3, r.getSpecies().name());
            ps.setString(4, r.getBreed());
            ps.setString(5, r.getGender().name());
            ps.setObject(6, r.getAgeMonths(), Types.INTEGER);
            ps.setString(7, r.getColor());
            ps.setString(8, r.getDescription());
            ps.setString(9, r.getReason());
            ps.setString(10, r.getImageUrl());
            ps.setString(11, r.getStatus().name());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        }
        return -1;
    }

    public RehomeRequest findById(int id) throws SQLException {
        String sql = BASE_SELECT + "WHERE r.request_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public List<RehomeRequest> findByCustomer(int customerId) throws SQLException {
        String sql = BASE_SELECT + "WHERE r.customer_id = ? ORDER BY r.created_at DESC";
        List<RehomeRequest> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    public List<RehomeRequest> findAll(RequestStatus filter) throws SQLException {
        String sql = BASE_SELECT +
                (filter == null ? "" : "WHERE r.status = ? ") +
                "ORDER BY r.created_at DESC";
        List<RehomeRequest> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            if (filter != null) ps.setString(1, filter.name());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    public boolean updateStatus(int requestId, RequestStatus status,
                                Integer reviewedByAdminId, String notes, Integer createdAnimalId)
            throws SQLException {
        String sql = "UPDATE rehome_requests " +
                     "SET status = ?, reviewed_by = ?, reviewed_at = CURRENT_TIMESTAMP, " +
                     "decision_notes = ?, animal_id = ? WHERE request_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, status.name());
            ps.setObject(2, reviewedByAdminId, Types.INTEGER);
            ps.setString(3, notes);
            ps.setObject(4, createdAnimalId, Types.INTEGER);
            ps.setInt(5, requestId);
            return ps.executeUpdate() > 0;
        }
    }

    private RehomeRequest map(ResultSet rs) throws SQLException {
        RehomeRequest r = new RehomeRequest();
        r.setRequestId(rs.getInt("request_id"));
        r.setCustomerId(rs.getInt("customer_id"));
        r.setName(rs.getString("name"));
        r.setSpecies(Species.valueOf(rs.getString("species")));
        r.setBreed(rs.getString("breed"));
        r.setGender(Gender.valueOf(rs.getString("gender")));
        int age = rs.getInt("age_months");
        r.setAgeMonths(rs.wasNull() ? null : age);
        r.setColor(rs.getString("color"));
        r.setDescription(rs.getString("description"));
        r.setReason(rs.getString("reason"));
        r.setImageUrl(rs.getString("image_url"));
        r.setStatus(RequestStatus.valueOf(rs.getString("status")));
        int rb = rs.getInt("reviewed_by");
        r.setReviewedBy(rs.wasNull() ? null : rb);
        r.setReviewedAt(rs.getTimestamp("reviewed_at"));
        r.setDecisionNotes(rs.getString("decision_notes"));
        int aid = rs.getInt("animal_id");
        r.setAnimalId(rs.wasNull() ? null : aid);
        r.setCreatedAt(rs.getTimestamp("created_at"));
        r.setUpdatedAt(rs.getTimestamp("updated_at"));
        r.setCustomerName(rs.getString("customer_name"));
        return r;
    }
}