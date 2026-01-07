package com.gymsystem.controllers;

import javafx.animation.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

public class AccueilController implements Initializable {

    @FXML private AnchorPane glassPane;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        glassPane.setOpacity(0);
        glassPane.setTranslateY(-18);

        FadeTransition fade = new FadeTransition(Duration.millis(700), glassPane);
        fade.setFromValue(0.0);
        fade.setToValue(1.0);

        TranslateTransition translate = new TranslateTransition(Duration.millis(700), glassPane);
        translate.setFromY(-18);
        translate.setToY(0);

        ParallelTransition panelIn = new ParallelTransition(fade, translate);
        panelIn.setInterpolator(Interpolator.EASE_OUT);
        panelIn.play();

        emailField.focusedProperty().addListener((obs, oldV, newV) -> {
            if (newV) animateField(emailField);
        });
        passwordField.focusedProperty().addListener((obs, oldV, newV) -> {
            if (newV) animateField(passwordField);
        });
    }

    private void animateField(TextField tf) {
        TranslateTransition tt = new TranslateTransition(Duration.millis(180), tf);
        tt.setFromY(-3);
        tt.setToY(0);
        tt.setInterpolator(Interpolator.EASE_OUT);
        tt.play();
    }

    @FXML
    //Partie 2 : La connexion utilisateur
    private void handleLogin(ActionEvent event) {
        String email = emailField.getText().trim();
        String password = passwordField.getText().trim();

        if (email.isEmpty() || password.isEmpty()) {
            showError("Veuillez entrer email et mot de passe.");
            return;
        }

        try (Connection conn = com.gymsystem.utils.DatabaseConnection.getConnection()) {
            String sql = "SELECT id, first_login FROM users WHERE email = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            //remplire parametre
            stmt.setString(1, email);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
           //Exécuter la requête et récupérer le résultat

            if (rs.next()) {
                int userId = rs.getInt("id");
                boolean isFirstLogin = rs.getBoolean("first_login");

                CurrentUser.setCurrentUserId(userId);

                Stage stage = (Stage) emailField.getScene().getWindow();

                if (isFirstLogin) {
                    Parent root = FXMLLoader.load(getClass().getResource("/views/change_password.fxml"));
                    stage.setScene(new Scene(root));
                } else {
                    Parent root = FXMLLoader.load(getClass().getResource("/views/premierpage.fxml"));
                    stage.setScene(new Scene(root));
                }
                stage.show();
            } else {
                showError("Email ou mot de passe incorrect.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            showError("Erreur de base de données.");
        }
    }

    private void showError(String message) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}