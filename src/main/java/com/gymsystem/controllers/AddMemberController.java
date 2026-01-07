package com.gymsystem.controllers;

import com.gymsystem.models.Membre;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class AddMemberController {

    @FXML private TextField txtName;
    @FXML private TextField txtAddress;
    @FXML private TextField txtPhone;
    @FXML private ComboBox<String> cmbGender;
    @FXML private ComboBox<String> cmbStatus;
    @FXML private Button btnDelete;

    private MembreController parentController;
    private Membre editedMember;

    @FXML
    public void initialize() {
        cmbGender.getItems().addAll("Homme", "Femme");
        cmbStatus.getItems().addAll("ACTIF", "INACTIF");
    }

    public void setMembre(Membre m) {
        this.editedMember = m;
        txtName.setText(m.getName());
        txtAddress.setText(m.getAddress());
        txtPhone.setText(m.getPhoneNumber());
        cmbGender.setValue(m.getGender());
        cmbStatus.setValue(m.getStatus());
        btnDelete.setVisible(true);
    }

    public void setParentController(MembreController controller) {
        this.parentController = controller;
    }

    @FXML
    private void onSave() {
        try {
            validate();
            Membre m = new Membre(
                    editedMember == null ? 0 : editedMember.getId(),
                    txtName.getText().trim(),
                    txtAddress.getText().trim(),
                    txtPhone.getText().trim(),
                    cmbGender.getValue(),
                    cmbStatus.getValue()
            );

            if (editedMember == null)
                parentController.addMemberToDatabase(m);
            else
                parentController.updateMemberInDatabase(m);

            closeWindow();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
        }
    }

    @FXML
    private void onDelete() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Voulez-vous supprimer ce membre ?",
                ButtonType.OK, ButtonType.CANCEL);

        if (confirm.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            parentController.deleteMemberFromForm(editedMember);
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
