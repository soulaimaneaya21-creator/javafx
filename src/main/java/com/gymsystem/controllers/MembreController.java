package com.gymsystem.controllers;

import com.gymsystem.models.Membre;
import com.gymsystem.service.MembreService;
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

public class MembreController {

    @FXML private TableView<Membre> membersTable;
    @FXML private TableColumn<Membre, Integer> colId;
    @FXML private TableColumn<Membre, String> colName;
    @FXML private TableColumn<Membre, String> colAddress;
    @FXML private TableColumn<Membre, String> colPhone;
    @FXML private TableColumn<Membre, String> colGender;
    @FXML private TableColumn<Membre, String> colStatus;
    @FXML private TextField searchField;

    private final MembreService membreService = new MembreService();
    private ObservableList<Membre> masterData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        configureColumns();
        loadMembers();

        membersTable.setRowFactory(tv -> {
            TableRow<Membre> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && !row.isEmpty()) {
                    Membre m = row.getItem();
                    openMemberForm(m);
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
    }

    private void loadMembers() {
        try {
            masterData.setAll(membreService.listerTous());
            membersTable.setItems(masterData);
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de charger les membres.");
        }
    }

    @FXML
    private void onAddMember() {
        openMemberForm(null);
    }

    private void openMemberForm(Membre toEdit) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/MemberForm.fxml"));
            Parent root = loader.load();
            AddMemberController controller = loader.getController();
            controller.setParentController(this);

            if (toEdit != null) {
                controller.setMembre(toEdit);
            }

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(toEdit == null ? "Ajouter un membre" : "Modifier un membre");
            stage.setScene(new Scene(root));
            stage.showAndWait();

            loadMembers();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de charger le formulaire.");
        }
    }

    public void addMemberToDatabase(Membre m) {
        try {
            Membre saved = membreService.ajouter(m);
            masterData.add(saved);
        } catch (Exception e) {
            showAlert("Erreur", e.getMessage());
        }
    }

    public void updateMemberInDatabase(Membre m) {
        try {
            membreService.modifier(m);
            loadMembers();
        } catch (Exception e) {
            showAlert("Erreur", e.getMessage());
        }
    }

    public void deleteMemberFromForm(Membre m) {
        try {
            membreService.supprimer(m.getId());
            masterData.remove(m);
        } catch (Exception e) {
            showAlert("Erreur", e.getMessage());
        }
    }

    @FXML
    private void onSearch() {
        String query = searchField.getText().trim().toLowerCase();
        ObservableList<Membre> filtered = FXCollections.observableArrayList();
        for (Membre m : masterData) {
            if (m.getName().toLowerCase().contains(query) ||
                    m.getPhoneNumber().toLowerCase().contains(query)) {
                filtered.add(m);
            }
        }
        membersTable.setItems(filtered);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}