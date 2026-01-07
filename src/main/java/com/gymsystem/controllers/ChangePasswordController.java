package com.gymsystem.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ChangePasswordController {

    @FXML private PasswordField newPasswordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label errorLabel;

    @FXML
    private void handleSave() {
        String newPassword = newPasswordField.getText().trim();
        String confirmPassword = confirmPasswordField.getText().trim();

        if (newPassword.isEmpty()) {
            showError("Veuillez entrer un nouveau mot de passe.");
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            showError("Les mots de passe ne correspondent pas.");
            return;
        }

        int userId = CurrentUser.getCurrentUserId();
        if (userId == 0) {
            showError("Utilisateur non connecté. Veuillez vous reconnecter.");
            return;
        }

        try (Connection conn = com.gymsystem.utils.DatabaseConnection.getConnection()) {
            if (conn == null || conn.isClosed()) {
                throw new SQLException("Connexion à la base de données impossible.");
            }

            String sql = "UPDATE users SET password = ?, first_login = FALSE WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, newPassword);
            stmt.setInt(2, userId);

            int rowsUpdated = stmt.executeUpdate();

            if (rowsUpdated > 0) {
                showSuccess("Mot de passe mis à jour avec succès !");
                Stage stage = (Stage) newPasswordField.getScene().getWindow();
                Parent root = FXMLLoader.load(getClass().getResource("/views/premierpage.fxml"));
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("GymPro - Tableau de bord");
                stage.show();
            } else {
                showError("Aucun utilisateur trouvé avec cet ID.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            showError("Erreur de connexion à la base de données. Voir console pour plus de détails.");
        }
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
    }

    private void showSuccess(String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Succès");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}