package com.gymsystem.service;

import com.gymsystem.dao.impl.AbonnementDAO;
import com.gymsystem.models.Abonnement;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class AbonnementService {

    private final AbonnementDAO abonnementDAO;

    public AbonnementService() {
        this.abonnementDAO = new AbonnementDAO(); // Initialisation du DAO
    }


    public void createAbonnement(int memberId, LocalDate dateDebut, LocalDate dateFin) throws SQLException {
        if (dateDebut.isAfter(dateFin)) {
            throw new IllegalArgumentException("La date de début ne peut pas être après la date de fin.");
        }

        Abonnement abonnement = new Abonnement(memberId, dateDebut, dateFin);

        abonnementDAO.save(abonnement);
        System.out.println("Abonnement créé avec succès.");
    }


    public Optional<Abonnement> getAbonnementById(int subscriptionId) throws SQLException {
        return abonnementDAO.findById(subscriptionId);
    }


    public void updateAbonnement(Abonnement abonnement) throws SQLException {
        abonnementDAO.update(abonnement);
        System.out.println("Abonnement mis à jour avec succès.");
    }


    public boolean deleteAbonnement(int subscriptionId) throws SQLException {
        return abonnementDAO.delete(subscriptionId);
    }


    public List<Abonnement> getAllAbonnements() throws SQLException {
        return abonnementDAO.findAll();
    }


    public long countAbonnements() throws SQLException {
        return abonnementDAO.count();
    }
}