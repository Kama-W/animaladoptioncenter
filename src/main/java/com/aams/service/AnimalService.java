package com.aams.service;

import com.aams.dao.AnimalDAO;
import com.aams.model.Animal;
import com.aams.model.enums.AnimalStatus;
import com.aams.model.enums.Gender;
import com.aams.model.enums.Species;

import java.sql.SQLException;
import java.util.List;

public class AnimalService {

    private final AnimalDAO animalDAO = new AnimalDAO();

    public List<Animal> listForStaff() throws SQLException { return animalDAO.findAll(true); }
    public List<Animal> listForPublic() throws SQLException { return animalDAO.findPublicAvailable(); }

    /** Donation dropdown — only animals still waiting for a home. */
    public List<Animal> listForDonation() throws SQLException { return animalDAO.findDonationTargets(); }

    public Animal getById(int id) throws SQLException { return animalDAO.findById(id); }

    public int totalInCenter() throws SQLException {
        return animalDAO.countInCenter();
    }
    public int totalByStatus(AnimalStatus status) throws SQLException {
        return animalDAO.countByStatus(status);
    }
    
    public Animal getFeaturedAnimal() throws SQLException {
    return animalDAO.findRandomFeaturedWithImage();
    }

    public Animal create(String name, String speciesStr, String breed, String genderStr,
                         Integer ageMonths, String color, String description,
                         String statusStr, String imageUrl, Integer createdBy)
            throws SQLException {

        Animal a = new Animal();
        a.setName(requireNonBlank(name, "Name"));
        a.setSpecies(parseEnum(Species.class, speciesStr, "Species"));
        a.setBreed(trimOrNull(breed));
        a.setGender(parseEnum(Gender.class, genderStr, "Gender"));
        a.setAgeMonths(ageMonths == null || ageMonths < 0 ? null : ageMonths);
        a.setColor(trimOrNull(color));
        a.setDescription(trimOrNull(description));
        a.setStatus(parseEnum(AnimalStatus.class, statusStr, "Status"));
        a.setImageUrl(trimOrNull(imageUrl));
        a.setCreatedBy(createdBy);
        int id = animalDAO.insert(a);
        a.setAnimalId(id);
        return a;
    }

    public boolean update(int animalId, String name, String speciesStr, String breed,
                          String genderStr, Integer ageMonths, String color, String description,
                          String statusStr, String imageUrl) throws SQLException {

        Animal a = animalDAO.findById(animalId);
        if (a == null) return false;

        a.setName(requireNonBlank(name, "Name"));
        a.setSpecies(parseEnum(Species.class, speciesStr, "Species"));
        a.setBreed(trimOrNull(breed));
        a.setGender(parseEnum(Gender.class, genderStr, "Gender"));
        a.setAgeMonths(ageMonths == null || ageMonths < 0 ? null : ageMonths);
        a.setColor(trimOrNull(color));
        a.setDescription(trimOrNull(description));
        a.setStatus(parseEnum(AnimalStatus.class, statusStr, "Status"));
        a.setImageUrl(trimOrNull(imageUrl));
        return animalDAO.update(a);
    }

    public boolean archive(int animalId) throws SQLException {
        return animalDAO.archive(animalId);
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