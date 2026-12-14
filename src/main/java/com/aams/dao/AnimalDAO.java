package com.aams.dao;

import com.aams.dao.util.DBConnection;
import com.aams.model.Animal;
import com.aams.model.enums.AnimalStatus;
import com.aams.model.enums.Gender;
import com.aams.model.enums.Species;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnimalDAO {

    public List<Animal> findAll(boolean includeArchived) throws SQLException {
        String sql = "SELECT * FROM animals " +
                     (includeArchived ? "" : "WHERE status <> 'ARCHIVED' ") +
                     "ORDER BY created_at DESC";
        List<Animal> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }
/** Pick one public animal that has a photo, chosen at random. */
public Animal findRandomFeaturedWithImage() throws SQLException {
    String sql = "SELECT * FROM animals " +
                 "WHERE status IN ('AVAILABLE','PENDING') " +
                 "AND image_url IS NOT NULL AND image_url <> '' " +
                 "ORDER BY RAND() LIMIT 1";
    try (Connection c = DBConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        if (rs.next()) return map(rs);
    }
    return null;
}
    public List<Animal> findPublicAvailable() throws SQLException {
        String sql = "SELECT * FROM animals WHERE status IN ('AVAILABLE','PENDING') " +
                     "ORDER BY created_at DESC";
        List<Animal> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    /** Donation targets: only animals still in the center. */
    public List<Animal> findDonationTargets() throws SQLException {
        String sql = "SELECT * FROM animals WHERE status IN ('AVAILABLE','PENDING') " +
                     "ORDER BY name";
        List<Animal> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public Animal findById(int animalId) throws SQLException {
        String sql = "SELECT * FROM animals WHERE animal_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, animalId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public int insert(Animal a) throws SQLException {
        String sql = "INSERT INTO animals " +
                     "(name, species, breed, gender, age_months, color, description, status, image_url, created_by) " +
                     "VALUES (?,?,?,?,?,?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, a.getName());
            ps.setString(2, a.getSpecies().name());
            ps.setString(3, a.getBreed());
            ps.setString(4, a.getGender().name());
            ps.setObject(5, a.getAgeMonths(), Types.INTEGER);
            ps.setString(6, a.getColor());
            ps.setString(7, a.getDescription());
            ps.setString(8, a.getStatus().name());
            ps.setString(9, a.getImageUrl());
            ps.setObject(10, a.getCreatedBy(), Types.INTEGER);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        }
        return -1;
    }

    public boolean update(Animal a) throws SQLException {
        String sql = "UPDATE animals SET " +
                     "name=?, species=?, breed=?, gender=?, age_months=?, color=?, " +
                     "description=?, status=?, image_url=? WHERE animal_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, a.getName());
            ps.setString(2, a.getSpecies().name());
            ps.setString(3, a.getBreed());
            ps.setString(4, a.getGender().name());
            ps.setObject(5, a.getAgeMonths(), Types.INTEGER);
            ps.setString(6, a.getColor());
            ps.setString(7, a.getDescription());
            ps.setString(8, a.getStatus().name());
            ps.setString(9, a.getImageUrl());
            ps.setInt(10, a.getAnimalId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean archive(int animalId) throws SQLException {
        String sql = "UPDATE animals SET status = 'ARCHIVED' WHERE animal_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, animalId);
            return ps.executeUpdate() > 0;
        }
    }

    public int countInCenter() throws SQLException {
        String sql = "SELECT COUNT(*) FROM animals WHERE status IN ('AVAILABLE','PENDING')";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    public int countByStatus(AnimalStatus status) throws SQLException {
        String sql = "SELECT COUNT(*) FROM animals WHERE status = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, status.name());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return 0;
    }

    private Animal map(ResultSet rs) throws SQLException {
        Animal a = new Animal();
        a.setAnimalId(rs.getInt("animal_id"));
        a.setName(rs.getString("name"));
        a.setSpecies(Species.valueOf(rs.getString("species")));
        a.setBreed(rs.getString("breed"));
        a.setGender(Gender.valueOf(rs.getString("gender")));
        int age = rs.getInt("age_months");
        a.setAgeMonths(rs.wasNull() ? null : age);
        a.setColor(rs.getString("color"));
        a.setDescription(rs.getString("description"));
        a.setStatus(AnimalStatus.valueOf(rs.getString("status")));
        a.setImageUrl(rs.getString("image_url"));
        int cb = rs.getInt("created_by");
        a.setCreatedBy(rs.wasNull() ? null : cb);
        a.setCreatedAt(rs.getTimestamp("created_at"));
        a.setUpdatedAt(rs.getTimestamp("updated_at"));
        return a;
    }
}