package com.gymsystem.models;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;

public class User {
    private int userId;
    private String email;
    private String passwordHash; // Mot de passe hashé
    private boolean firstLogin;  // Indique si c'est la première connexion
    private LocalDateTime createdAt; // Date de création

    // Constructeur complet (pour récupérer un utilisateur depuis la BD)
    public User(int userId, String email, String passwordHash, boolean firstLogin, LocalDateTime createdAt) {
        this.userId = userId;
        this.email = email;
        this.passwordHash = passwordHash;
        this.firstLogin = firstLogin;
        this.createdAt = createdAt;
    }

    // Constructeur sans ID (pour créer un nouvel utilisateur)
    public User(String email, String password, boolean firstLogin) {
        this.email = email;
        this.passwordHash = hashPassword(password); // Hash immédiat du mot de passe
        this.firstLogin = firstLogin;
        this.createdAt = LocalDateTime.now(); // Date actuelle
    }

    /**
     * Authentifie l'utilisateur avec un mot de passe donné.
     *
     * @param password Le mot de passe en clair à vérifier
     * @return true si le mot de passe est correct, false sinon
     */
    public boolean authenticate(String password) {
        String hashedPassword = hashPassword(password);
        return this.passwordHash.equals(hashedPassword);
    }

    /**
     * Change le mot de passe de l'utilisateur.
     *
     * @param newPassword Le nouveau mot de passe en clair
     */
    public void changePassword(String newPassword) {
        this.passwordHash = hashPassword(newPassword);
        this.firstLogin = false; // Après le changement, ce n'est plus la première connexion
    }

    /**
     * Hash le mot de passe avec SHA-256.
     *
     * @param password Le mot de passe en clair
     * @return Le mot de passe hashé sous forme de chaîne hexadécimale
     */
    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Erreur lors du hashage du mot de passe", e);
        }
    }

    // ------------------- GETTERS & SETTERS -------------------

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public boolean isFirstLogin() { return firstLogin; }
    public void setFirstLogin(boolean firstLogin) { this.firstLogin = firstLogin; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", email='" + email + '\'' +
                ", firstLogin=" + firstLogin +
                ", createdAt=" + createdAt +
                '}';
    }
}