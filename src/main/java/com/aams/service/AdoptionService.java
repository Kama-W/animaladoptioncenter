package com.aams.service;

import com.aams.dao.AdoptionApplicationDAO;
import com.aams.dao.AnimalDAO;
import com.aams.model.AdoptionApplication;
import com.aams.model.Animal;
import com.aams.model.enums.AnimalStatus;
import com.aams.model.enums.ApplicationStatus;

import java.sql.SQLException;
import java.util.List;

public class AdoptionService {

    private final AdoptionApplicationDAO appDAO = new AdoptionApplicationDAO();
    private final AnimalDAO animalDAO = new AnimalDAO();

    public List<AdoptionApplication> listForCustomer(int customerId) throws SQLException {
        return appDAO.findByCustomer(customerId);
    }

    public List<AdoptionApplication> listForStaff(ApplicationStatus filter) throws SQLException {
        return appDAO.findAll(filter);
    }

    public AdoptionApplication getById(int id) throws SQLException {
        return appDAO.findById(id);
    }

    public AdoptionApplication submit(int customerId, int animalId, String message)
            throws SQLException {

        Animal animal = animalDAO.findById(animalId);
        if (animal == null) throw new IllegalArgumentException("Animal not found.");
        if (animal.getStatus() != AnimalStatus.AVAILABLE)
            throw new IllegalArgumentException("This animal is no longer available for adoption.");
        if (appDAO.existsOpenForCustomerAndAnimal(customerId, animalId))
            throw new IllegalArgumentException("You already applied for this animal.");

        AdoptionApplication app = new AdoptionApplication();
        app.setCustomerId(customerId);
        app.setAnimalId(animalId);
        app.setMessage(trimOrNull(message));
        app.setStatus(ApplicationStatus.SUBMITTED);

        int id = appDAO.insert(app);
        app.setApplicationId(id);

        animal.setStatus(AnimalStatus.PENDING);
        animalDAO.update(animal);

        return app;
    }

    public AdoptionApplication markUnderReview(int applicationId) throws SQLException {
        AdoptionApplication app = requireApp(applicationId);
        if (app.getStatus() != ApplicationStatus.SUBMITTED)
            throw new IllegalArgumentException("Only SUBMITTED applications can be moved to UNDER_REVIEW.");
        appDAO.updateStatus(applicationId, ApplicationStatus.UNDER_REVIEW, null, null);
        return appDAO.findById(applicationId);
    }

    public void approve(int applicationId, int adminId, String notes) throws SQLException {
        AdoptionApplication app = requireApp(applicationId);
        if (app.getStatus() == ApplicationStatus.APPROVED)
            throw new IllegalArgumentException("Already approved.");
        if (app.getStatus() == ApplicationStatus.REJECTED)
            throw new IllegalArgumentException("Cannot approve a rejected application.");

        appDAO.updateStatus(applicationId, ApplicationStatus.APPROVED, adminId, trimOrNull(notes));

        Animal animal = animalDAO.findById(app.getAnimalId());
        if (animal != null) {
            animal.setStatus(AnimalStatus.ADOPTED);
            animalDAO.update(animal);
        }

        List<AdoptionApplication> others = appDAO.findAll(ApplicationStatus.SUBMITTED);
        others.addAll(appDAO.findAll(ApplicationStatus.UNDER_REVIEW));
        for (AdoptionApplication other : others) {
            if (other.getAnimalId() == app.getAnimalId()
                    && other.getApplicationId() != applicationId) {
                appDAO.updateStatus(other.getApplicationId(),
                        ApplicationStatus.REJECTED, adminId,
                        "Animal adopted by another applicant.");
            }
        }
    }

    public void reject(int applicationId, int adminId, String notes) throws SQLException {
        AdoptionApplication app = requireApp(applicationId);
        if (app.getStatus() == ApplicationStatus.APPROVED)
            throw new IllegalArgumentException("Cannot reject an approved application.");
        if (app.getStatus() == ApplicationStatus.REJECTED)
            throw new IllegalArgumentException("Already rejected.");

        appDAO.updateStatus(applicationId, ApplicationStatus.REJECTED, adminId, trimOrNull(notes));

        if (!appDAO.hasOpenApplicationForAnimal(app.getAnimalId())) {
            Animal animal = animalDAO.findById(app.getAnimalId());
            if (animal != null && animal.getStatus() == AnimalStatus.PENDING) {
                animal.setStatus(AnimalStatus.AVAILABLE);
                animalDAO.update(animal);
            }
        }
    }

    // ---------- Module 6 stats ----------

    public int adoptionsPastWeek() throws SQLException {
        return appDAO.countApprovedSinceDays(7);
    }

    public int adoptionsPastMonth() throws SQLException {
        return appDAO.countApprovedSinceDays(30);
    }

    public int approvedCount() throws SQLException {
        return appDAO.countByStatus(ApplicationStatus.APPROVED);
    }

    public int pendingCount() throws SQLException {
        return appDAO.countPending();
    }

    private AdoptionApplication requireApp(int id) throws SQLException {
        AdoptionApplication app = appDAO.findById(id);
        if (app == null) throw new IllegalArgumentException("Application not found.");
        return app;
    }

    private static String trimOrNull(String v) {
        if (v == null) return null;
        String t = v.trim();
        return t.isEmpty() ? null : t;
    }
}