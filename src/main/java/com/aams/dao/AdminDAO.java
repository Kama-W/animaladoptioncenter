package com.aams.dao;

import com.aams.dao.util.DBConnection;
import com.aams.model.Admin;

import java.sql.*;

public class AdminDAO {

    public Admin findByUserId(int userId) throws SQLException {
        String sql = "SELECT * FROM admins WHERE user_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Admin a = new Admin();
                    a.setAdminId(rs.getInt("admin_id"));
                    a.setUserId(rs.getInt("user_id"));
                    a.setFullName(rs.getString("full_name"));
                    a.setPhone(rs.getString("phone"));
                    return a;
                }
            }
        }
        return null;
    }
}