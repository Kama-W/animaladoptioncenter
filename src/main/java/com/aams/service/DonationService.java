package com.aams.service;

import com.aams.dao.AnimalDAO;
import com.aams.dao.DonationDAO;
import com.aams.model.Animal;
import com.aams.model.Donation;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.List;

public class DonationService {

    private final DonationDAO donationDAO = new DonationDAO();
    private final AnimalDAO animalDAO = new AnimalDAO();

    public Donation donate(int customerId, Integer animalId, String amountStr, String message)
            throws SQLException {

        BigDecimal amount = parseAmount(amountStr);

        if (animalId != null) {
            Animal animal = animalDAO.findById(animalId);
            if (animal == null)
                throw new IllegalArgumentException("Selected animal does not exist.");
        }

        Donation d = new Donation();
        d.setCustomerId(customerId);
        d.setAnimalId(animalId);
        d.setAmount(amount);
        d.setMessage(trimOrNull(message));

        int id = donationDAO.insert(d);
        d.setDonationId(id);
        return d;
    }

    public List<Donation> listForCustomer(int customerId) throws SQLException {
        return donationDAO.findByCustomer(customerId);
    }

    public List<Donation> listAll() throws SQLException {
        return donationDAO.findAll();
    }

    public BigDecimal totalForCustomer(int customerId) throws SQLException {
        return donationDAO.totalForCustomer(customerId);
    }

    public BigDecimal totalAll() throws SQLException {
        return donationDAO.totalAll();
    }

    private static BigDecimal parseAmount(String amountStr) {
        if (amountStr == null || amountStr.trim().isEmpty())
            throw new IllegalArgumentException("Amount is required.");
        try {
            BigDecimal amount = new BigDecimal(amountStr.trim())
                    .setScale(2, RoundingMode.HALF_UP);
            if (amount.compareTo(new BigDecimal("1.00")) < 0)
                throw new IllegalArgumentException("Minimum donation is RM 1.00.");
            if (amount.compareTo(new BigDecimal("100000.00")) > 0)
                throw new IllegalArgumentException("Maximum single donation is RM 100,000.00.");
            return amount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid amount.");
        }
    }

    private static String trimOrNull(String v) {
        if (v == null) return null;
        String t = v.trim();
        return t.isEmpty() ? null : t;
    }
}