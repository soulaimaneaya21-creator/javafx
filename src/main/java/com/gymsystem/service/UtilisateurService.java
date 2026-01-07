package com.gymsystem.service;

import com.gymsystem.dao.UtilisateurDAO;
import com.gymsystem.dao.impl.UtilisateurDAOImpl;
import com.gymsystem.models.User;

public class UtilisateurService {
    private final UtilisateurDAO utilisateurDAO;

    public UtilisateurService() {
        this.utilisateurDAO = new UtilisateurDAOImpl();
    }

    /**
     * Authentifie un utilisateur avec son email et mot de passe
     */
    public User authentifier(String email, String password) throws Exception {
        User utilisateur = utilisateurDAO.findByEmail(email);
        if (utilisateur != null && utilisateur.authenticate(password)) { // Vérifie le mot de passe hashé
            return utilisateur;
        }
        return null; // Échec de l'authentification
    }

    /**
     * Change le mot de passe d'un utilisateur
     */
    public void changerMotDePasse(String email, String nouveauMotDePasse) throws Exception {
        utilisateurDAO.updateMotDePasse(email, nouveauMotDePasse);
    }

    /**
     * Enregistre un nouvel utilisateur
     */
    public User creerUtilisateur(String email, String password) throws Exception {
        User nouvelUtilisateur = new User(email, password, true); // Premier login = true
        return utilisateurDAO.save(nouvelUtilisateur);
    }
}