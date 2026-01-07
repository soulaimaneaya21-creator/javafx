package com.gymsystem.service;

import com.gymsystem.dao.impl.MembreDAO;
import com.gymsystem.dao.base.BaseDAO;
import com.gymsystem.models.Membre;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class MembreService {

    private final BaseDAO<Membre, Integer> membreDAO = new MembreDAO();

    // ================= AJOUTER =================
    public Membre ajouter(Membre m) throws Exception {

        if (m.getName() == null || m.getName().trim().isEmpty()) {
            throw new Exception("Le nom est obligatoire");
        }

        if (m.getPhoneNumber() == null || m.getPhoneNumber().trim().isEmpty()) {
            throw new Exception("Le téléphone est obligatoire");
        }

        return membreDAO.save(m);
    }

    // ================= MODIFIER =================
    public Membre modifier(Membre m) throws Exception {

        if (m.getId() <= 0) {
            throw new Exception("ID invalide");
        }

        return membreDAO.update(m);
    }

    // ================= SUPPRIMER =================
    public boolean supprimer(int id) throws SQLException {
        return membreDAO.delete(id);
    }

    // ================= TROUVER PAR ID =================
    public Optional<Membre> trouverParId(int id) throws SQLException {
        return membreDAO.findById(id);
    }

    // ================= LISTE =================
    public List<Membre> listerTous() throws SQLException {
        return membreDAO.findAll();
    }
}
