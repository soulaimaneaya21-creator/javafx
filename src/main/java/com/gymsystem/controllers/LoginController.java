package com.gymsystem.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;

public class LoginController {

    @FXML
    private TextField emailField;
    @FXML private
    CustomPasswordField passwordField;

    @FXML
    private void handleLogin(ActionEvent event) throws IOException {
        String email = emailField.getText();
        String password = passwordField.getText();

        // Simulation backend : l'utilisateur doit changer son mot de passe la première fois
        boolean mustChangePassword = true; // tu vas remplacer ça par une vraie valeur plus tard

        if (mustChangePassword) {
            // Aller vers la page changement mot de passe
            FXMLLoader loader = new FXMLLoader(getClass().getResource("change_password.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } else {
            // Aller au tableau de bord
            FXMLLoader loader = new FXMLLoader(getClass().getResource("dashboard.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        }
    }
}
