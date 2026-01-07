package com.gymsystem.service;

import com.gymsystem.dao.impl.CoachDAO;
import com.gymsystem.dao.base.BaseDAO;
import com.gymsystem.models.Coach;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class CoachService {

    private final BaseDAO<Coach, Integer> coachDAO = new CoachDAO();

    // ================= AJOUTER =================
    public Coach ajouter(Coach c) throws Exception {

        if (c.getName() == null || c.getName().trim().isEmpty()) {
            throw new Exception("Le nom est obligatoire");
        }

        if (c.getPhoneNumber() == null || c.getPhoneNumber().trim().isEmpty()) {
            throw new Exception("Le téléphone est obligatoire");
        }

        return coachDAO.save(c);
    }

    // ================= MODIFIER =================
    public Coach modifier(Coach c) throws Exception {

        if (c.getId() <= 0) {
            throw new Exception("ID invalide");
        }

        return coachDAO.update(c);
    }

    // ================= SUPPRIMER =================
    public boolean supprimer(int id) throws SQLException {
        return coachDAO.delete(id);
    }

    // ================= TROUVER PAR ID =================
    public Optional<Coach> trouverParId(int id) throws SQLException {
        return coachDAO.findById(id);
    }

    // ================= LISTE =================
    public List<Coach> listerTous() throws SQLException {
        return coachDAO.findAll();
    }
}