package com.aams.dao;

import com.aams.dao.util.DBConnection;
import com.aams.model.Customer;

import java.sql.*;

public class CustomerDAO {

    public Customer findByUserId(int userId) throws SQLException {
        String sql = "SELECT * FROM customers WHERE user_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public Customer findByCustomerId(int customerId) throws SQLException {
        String sql = "SELECT * FROM customers WHERE customer_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public void insert(Customer customer) throws SQLException {
        String sql = "INSERT INTO customers (user_id, full_name, phone, address) VALUES (?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, customer.getUserId());
            ps.setString(2, customer.getFullName());
            ps.setString(3, customer.getPhone());
            ps.setString(4, customer.getAddress());
            ps.executeUpdate();
        }
    }

    private Customer map(ResultSet rs) throws SQLException {
        Customer cu = new Customer();
        cu.setCustomerId(rs.getInt("customer_id"));
        cu.setUserId(rs.getInt("user_id"));
        cu.setFullName(rs.getString("full_name"));
        cu.setPhone(rs.getString("phone"));
        cu.setAddress(rs.getString("address"));
        return cu;
    }
}