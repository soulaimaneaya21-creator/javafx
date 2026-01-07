package com.gym.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import java.io.IOException;

public class MainDashboardController {

    @FXML private StackPane mainContent; // correspond à fx:id="mainContent" dans le FXML

    @FXML
    private void showDashboard() {
        loadView("/views/dashboard_content.fxml");
    }

    @FXML
    private void showMembers() {
        loadView("/views/membersView.fxml");
    }


    @FXML
    private void showCoach() {
        loadView("/views/CoachView.fxml");
    }

    @FXML
    private void showPayments() {
        loadView("/views/payments.fxml");
    }

    @FXML
    private void showSubscription() {
        loadView("/views/SubscriptionView.fxml");
    }
    @FXML
    private void openChangePassword() {
        loadView("/views/change_password.fxml");
    }

    @FXML
    private void goToProfile() {
        // À implémenter si besoin
    }

    @FXML
    private void logout() {
        // Retour à la page de connexion
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/acceuil.fxml"));
            mainContent.getScene().setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadView(String fxmlPath) {
        try {
            Parent view = FXMLLoader.load(getClass().getResource(fxmlPath));
            mainContent.getChildren().setAll(view);
        } catch (IOException e) {
            e.printStackTrace();
            // Afficher une alerte ou un message d'erreur
        }
    }


}