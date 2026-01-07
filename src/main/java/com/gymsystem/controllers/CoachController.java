package com.gymsystem.controllers;

import com.gymsystem.models.Coach;
import com.gymsystem.service.CoachService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class CoachController {

    @FXML private TableView<Coach> coachesTable;
    @FXML private TableColumn<Coach, Integer> colId;
    @FXML private TableColumn<Coach, String> colName;
    @FXML private TableColumn<Coach, String> colAddress;
    @FXML private TableColumn<Coach, String> colPhone;
    @FXML private TableColumn<Coach, String> colGender;
    @FXML private TableColumn<Coach, String> colStatus;
    @FXML private TextField searchField;

    private final CoachService coachService = new CoachService();
    private ObservableList<Coach> masterData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        configureColumns();
        loadCoaches();

        // ✅ Double-clic sur une ligne → ouvre le formulaire
        coachesTable.setRowFactory(tv -> {
            TableRow<Coach> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && !row.isEmpty()) {
                    Coach c = row.getItem();
                    openCoachForm(c);
                }
            });
            return row;
        });
    }

    private void configureColumns() {
        colId.setCellValueFactory(cell -> cell.getValue().idProperty().asObject());
        colName.setCellValueFactory(cell -> cell.getValue().nameProperty());
        colAddress.setCellValueFactory(cell -> cell.getValue().addressProperty());
        colPhone.setCellValueFactory(cell -> cell.getValue().phoneProperty());
        colGender.setCellValueFactory(cell -> cell.getValue().genderProperty());
        colStatus.setCellValueFactory(cell -> cell.getValue().statusProperty());
        // ❌ Pas de colActions
    }

    private void loadCoaches() {
        try {
            masterData.setAll(coachService.listerTous());
            coachesTable.setItems(masterData);
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de charger les coachs.");
        }
    }

    @FXML
    private void onAddCoach() {
        openCoachForm(null);
    }

    private void openCoachForm(Coach toEdit) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/AddEditCoachForm.fxml"));
            Parent root = loader.load();
            AddCoachController controller = loader.getController();
            controller.setParentController(this);

            if (toEdit != null) {
                controller.setCoach(toEdit);
            }

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(toEdit == null ? "Ajouter un coach" : "Modifier un coach");
            stage.setScene(new Scene(root));
            stage.showAndWait();

            loadCoaches();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de charger le formulaire.");
        }
    }

    // Méthodes appelées depuis le formulaire
    public void addCoachToDatabase(Coach c) {
        try {
            Coach saved = coachService.ajouter(c);
            masterData.add(saved);
        } catch (Exception e) {
            showAlert("Erreur", e.getMessage());
        }
    }

    public void updateCoachInDatabase(Coach c) {
        try {
            coachService.modifier(c);
            loadCoaches();
        } catch (Exception e) {
            showAlert("Erreur", e.getMessage());
        }
    }

    public void deleteCoachFromForm(Coach c) {
        try {
            coachService.supprimer(c.getId());
            masterData.remove(c);
        } catch (Exception e) {
            showAlert("Erreur", e.getMessage());
        }
    }

    @FXML
    private void onSearch() {
        String query = searchField.getText().trim().toLowerCase();
        ObservableList<Coach> filtered = FXCollections.observableArrayList();
        for (Coach c : masterData) {
            if (c.getName().toLowerCase().contains(query) ||
                    c.getPhoneNumber().toLowerCase().contains(query)) {
                filtered.add(c);
            }
        }
        coachesTable.setItems(filtered);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}