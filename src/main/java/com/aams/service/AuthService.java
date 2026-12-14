package com.aams.service;

import com.aams.dao.CustomerDAO;
import com.aams.dao.UserDAO;
import com.aams.model.Customer;
import com.aams.model.User;
import com.aams.model.enums.Role;
import com.aams.util.PasswordUtil;

import java.sql.SQLException;

public class AuthService {

    private final UserDAO userDAO = new UserDAO();
    private final CustomerDAO customerDAO = new CustomerDAO();

    /** Returns the User if credentials are valid, else null. */
    public User login(String username, String password) throws SQLException {
        User user = userDAO.findByUsername(username);
        if (user == null || !user.isActive()) return null;
        if (!PasswordUtil.verify(password, user.getPasswordHash())) return null;
        return user;
    }

    /**
     * Registers a new customer account (users + customers rows).
     * Throws IllegalArgumentException on validation failure.
     */
    public User registerCustomer(String username, String email, String password,
                                 String fullName, String phone, String address)
            throws SQLException {

        if (username == null || username.trim().length() < 3)
            throw new IllegalArgumentException("Username must be at least 3 characters.");
        if (password == null || password.length() < 6)
            throw new IllegalArgumentException("Password must be at least 6 characters.");
        if (userDAO.findByUsername(username) != null)
            throw new IllegalArgumentException("Username already taken.");
        if (userDAO.emailExists(email))
            throw new IllegalArgumentException("Email already registered.");

        User user = new User();
        user.setUsername(username.trim());
        user.setEmail(email.trim());
        user.setRole(Role.CUSTOMER);
        user.setActive(true);
        user.setPasswordHash(PasswordUtil.hash(password));

        int userId = userDAO.insert(user);
        user.setUserId(userId);

        Customer customer = new Customer();
        customer.setUserId(userId);
        customer.setFullName(fullName);
        customer.setPhone(phone);
        customer.setAddress(address);
        customerDAO.insert(customer);

        return user;
    }
}