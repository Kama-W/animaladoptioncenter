package com.aams.service;

import com.aams.dao.AnimalDAO;
import com.aams.dao.RehomeRequestDAO;
import com.aams.model.Animal;
import com.aams.model.RehomeRequest;
import com.aams.model.enums.AnimalStatus;
import com.aams.model.enums.Gender;
import com.aams.model.enums.RequestStatus;
import com.aams.model.enums.Species;

import java.sql.SQLException;
import java.util.List;

public class RehomeService {

    private final RehomeRequestDAO rehomeDAO = new RehomeRequestDAO();
    private final AnimalDAO animalDAO = new AnimalDAO();

    public List<RehomeRequest> listForCustomer(int customerId) throws SQLException {
        return rehomeDAO.findByCustomer(customerId);
    }

    public List<RehomeRequest> listForStaff(RequestStatus filter) throws SQLException {
        return rehomeDAO.findAll(filter);
    }

    public RehomeRequest getById(int id) throws SQLException {
        return rehomeDAO.findById(id);
    }

    public RehomeRequest submit(int customerId,
                                String name, String speciesStr, String breed,
                                String genderStr, Integer ageMonths, String color,
                                String description, String reason, String imageUrl)
            throws SQLException {

        RehomeRequest r = new RehomeRequest();
        r.setCustomerId(customerId);
        r.setName(requireNonBlank(name, "Animal name"));
        r.setSpecies(parseEnum(Species.class, speciesStr, "Species"));
        r.setBreed(trimOrNull(breed));
        r.setGender(parseEnum(Gender.class, genderStr, "Gender"));
        r.setAgeMonths(ageMonths == null || ageMonths < 0 ? null : ageMonths);
        r.setColor(trimOrNull(color));
        r.setDescription(trimOrNull(description));
        r.setReason(trimOrNull(reason));
        r.setImageUrl(trimOrNull(imageUrl));
        r.setStatus(RequestStatus.PENDING);

        int id = rehomeDAO.insert(r);
        r.setRequestId(id);
        return r;
    }

    /**
     * Approve: create the Animal row, mark request APPROVED, and link animal_id.
     */
    public void approve(int requestId, int adminId, String notes) throws SQLException {
        RehomeRequest req = requireRequest(requestId);
        if (req.getStatus() == RequestStatus.APPROVED)
            throw new IllegalArgumentException("This request is already approved.");
        if (req.getStatus() == RequestStatus.REJECTED)
            throw new IllegalArgumentException("Cannot approve a rejected request.");

        Animal animal = new Animal();
        animal.setName(req.getName());
        animal.setSpecies(req.getSpecies());
        animal.setBreed(req.getBreed());
        animal.setGender(req.getGender());
        animal.setAgeMonths(req.getAgeMonths());
        animal.setColor(req.getColor());
        animal.setDescription(req.getDescription());
        animal.setStatus(AnimalStatus.AVAILABLE);
        animal.setImageUrl(req.getImageUrl());
        animal.setCreatedBy(null); // created from rehome, not by admin

        int animalId = animalDAO.insert(animal);

        rehomeDAO.updateStatus(requestId, RequestStatus.APPROVED, adminId,
                trimOrNull(notes), animalId);
    }

    public void reject(int requestId, int adminId, String notes) throws SQLException {
        RehomeRequest req = requireRequest(requestId);
        if (req.getStatus() == RequestStatus.APPROVED)
            throw new IllegalArgumentException("Cannot reject an approved request.");
        if (req.getStatus() == RequestStatus.REJECTED)
            throw new IllegalArgumentException("Already rejected.");
        rehomeDAO.updateStatus(requestId, RequestStatus.REJECTED, adminId,
                trimOrNull(notes), null);
    }

    private RehomeRequest requireRequest(int id) throws SQLException {
        RehomeRequest r = rehomeDAO.findById(id);
        if (r == null) throw new IllegalArgumentException("Request not found.");
        return r;
    }

    private static String requireNonBlank(String v, String field) {
        if (v == null || v.trim().isEmpty())
            throw new IllegalArgumentException(field + " cannot be empty.");
        return v.trim();
    }
    private static String trimOrNull(String v) {
        if (v == null) return null;
        String t = v.trim();
        return t.isEmpty() ? null : t;
    }
    private static <E extends Enum<E>> E parseEnum(Class<E> type, String value, String field) {
        if (value == null || value.trim().isEmpty())
            throw new IllegalArgumentException(field + " is required.");
        try {
            return Enum.valueOf(type, value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid " + field + ": " + value);
        }
    }
}