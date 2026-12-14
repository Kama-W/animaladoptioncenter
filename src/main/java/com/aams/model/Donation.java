package com.aams.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Donation {
    private int donationId;
    private int customerId;
    private Integer animalId;
    private BigDecimal amount;
    private String message;
    private Timestamp donatedAt;

    // convenience join fields
    private String customerName;
    private String animalName;

    public int getDonationId() { return donationId; }
    public void setDonationId(int donationId) { this.donationId = donationId; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public Integer getAnimalId() { return animalId; }
    public void setAnimalId(Integer animalId) { this.animalId = animalId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Timestamp getDonatedAt() { return donatedAt; }
    public void setDonatedAt(Timestamp donatedAt) { this.donatedAt = donatedAt; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getAnimalName() { return animalName; }
    public void setAnimalName(String animalName) { this.animalName = animalName; }
}