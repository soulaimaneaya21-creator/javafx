package com.gymsystem.controllers;

import com.gymsystem.models.Coach;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class AddCoachController {

    @FXML private TextField txtName;
    @FXML private TextField txtAddress;
    @FXML private TextField txtPhone;
    @FXML private ComboBox<String> cmbGender;
    @FXML private ComboBox<String> cmbStatus;
    @FXML private Button btnDelete;

    private CoachController parentController;
    private Coach editedCoach;

    @FXML
    public void initialize() {
        cmbGender.getItems().addAll("Homme", "Femme");
        cmbStatus.getItems().addAll("ACTIVE", "INACTIVE");
    }

    public void setCoach(Coach c) {
        this.editedCoach = c;
        txtName.setText(c.getName());
        txtAddress.setText(c.getAddress());
        txtPhone.setText(c.getPhoneNumber());
        cmbGender.setValue(c.getGender());
        cmbStatus.setValue(c.getStatus());
        btnDelete.setVisible(true);
    }

    public void setParentController(CoachController controller) {
        this.parentController = controller;
    }

    @FXML
    private void onSave() {
        try {
            validate();
            Coach c = new Coach(
                    editedCoach == null ? 0 : editedCoach.getId(),
                    txtName.getText().trim(),
                    txtAddress.getText().trim(),
                    txtPhone.getText().trim(),
                    cmbGender.getValue(),
                    cmbStatus.getValue()
            );

            if (editedCoach == null)
                parentController.addCoachToDatabase(c);
            else
                parentController.updateCoachInDatabase(c);

            closeWindow();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
        }
    }

    @FXML
    private void onDelete() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Voulez-vous supprimer ce coach ?",
                ButtonType.OK, ButtonType.CANCEL);

        if (confirm.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            parentController.deleteCoachFromForm(editedCoach);
            closeWindow();
        }
    }

    @FXML
    private void onCancel() {
        closeWindow();
    }

    private void validate() {
        if (txtName.getText().isEmpty())
            throw new IllegalArgumentException("Nom requis");
        if (txtPhone.getText().isEmpty())
            throw new IllegalArgumentException("Téléphone requis");
        if (cmbGender.getValue() == null)
            throw new IllegalArgumentException("Genre requis");
        if (cmbStatus.getValue() == null)
            throw new IllegalArgumentException("Statut requis");
    }

    private void closeWindow() {
        ((Stage) txtName.getScene().getWindow()).close();
    }
}