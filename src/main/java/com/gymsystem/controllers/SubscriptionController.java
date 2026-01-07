package com.gymsystem.controllers;

import com.gymsystem.models.Abonnement;
import com.gymsystem.utils.DatabaseConnection;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.sql.*;
import java.time.LocalDate;

public class SubscriptionController {

    @FXML
    private TableView<Abonnement> subscriptionsTable;
    @FXML
    private TableColumn<Abonnement, Integer> colSubscriptionId;
    @FXML
    private TableColumn<Abonnement, Integer> colMemberId;
    @FXML
    private TableColumn<Abonnement, String> colStartDate;
    @FXML
    private TableColumn<Abonnement, String> colEndDate;

    private ObservableList<Abonnement> subscriptions = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        try {
            colSubscriptionId.setCellValueFactory(cellData -> cellData.getValue().subscriptionIdProperty().asObject());
            colMemberId.setCellValueFactory(cellData -> cellData.getValue().memberIdProperty().asObject());
            colStartDate.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDateDebut().toString()));
            colEndDate.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDateFin().toString()));

            loadSubscriptionsFromDatabase();

            subscriptionsTable.setItems(subscriptions);

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Erreur lors de l'initialisation du tableau des abonnements.");
        }
    }

    private void loadSubscriptionsFromDatabase() {
        String sql = "SELECT id, member_id, date_debut, date_fin FROM subscriptions";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int subscriptionId = rs.getInt("id");         // ← Utilise "id"
                int memberId = rs.getInt("member_id");
                LocalDate startDate = rs.getDate("date_debut").toLocalDate();
                LocalDate endDate = rs.getDate("date_fin").toLocalDate();

                subscriptions.add(new Abonnement(subscriptionId, memberId, startDate, endDate));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Erreur lors du chargement des abonnements depuis la base de données.");
        }
    }
}