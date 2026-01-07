package com.gymsystem.controllers;

import com.gymsystem.models.Membre;
import com.gymsystem.service.PaymentService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class PaymentController {

    @FXML
    private TableView<Membre> membersTable;
    @FXML
    private TableColumn<Membre, Integer> memberIdColumn;
    @FXML
    private TableColumn<Membre, String> memberNameColumn;
    @FXML
    private TableColumn<Membre, String> memberPhoneColumn;
    @FXML
    private TableColumn<Membre, String> memberAddressColumn;

    @FXML
    private TextField searchField;
    @FXML
    private TextField clientIdTextField;
    @FXML
    private ComboBox<Integer> durationComboBox;
    @FXML
    private Label totalAmountLabel;
    @FXML
    private Label dueDateLabel;

    private final PaymentService paymentService = new PaymentService();

    @FXML
    public void initialize() {
        memberIdColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        memberNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        memberPhoneColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        memberAddressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));

        loadMembers();

        ObservableList<Integer> durations = FXCollections.observableArrayList(1,2,3,4,5,6,7,8,9,10,11,12);
        durationComboBox.setItems(durations);

        durationComboBox.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                calculatePaymentDetails(newValue);
            }
        });

        membersTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                clientIdTextField.setText(String.valueOf(newSelection.getId()));
            }
        });
    }

    private void loadMembers() {
        try {
            membersTable.setItems(FXCollections.observableArrayList(paymentService.getAllMembers()));
        } catch (SQLException e) {
            showAlert("Erreur", "Impossible de charger les membres.");
            e.printStackTrace();
        }
    }

    private void calculatePaymentDetails(int durationInMonths) {
        double totalAmount = paymentService.calculateTotalAmount(durationInMonths);
        LocalDate dueDate = paymentService.calculateDueDate(durationInMonths);

        totalAmountLabel.setText(String.format("%.2f DH", totalAmount));
        dueDateLabel.setText(dueDate.toString());
    }

    @FXML
    private void handleValidatePayment() {
        try {
            String memberIdStr = clientIdTextField.getText().trim();
            if (memberIdStr.isEmpty()) {
                showAlert("Erreur", "Veuillez sélectionner un membre.");
                return;
            }

            int memberId = Integer.parseInt(memberIdStr);
            int durationInMonths = durationComboBox.getValue();

            paymentService.validatePayment(memberId, durationInMonths);

            showAlert("Succès", "Paiement validé avec succès !");
            loadMembers();
        } catch (NumberFormatException e) {
            showAlert("Erreur", "ID invalide. Veuillez entrer un nombre entier.");
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Erreur", "Erreur technique : " + e.getMessage());
        }
    }

    @FXML
    private void onSearch() {
        String searchText = searchField.getText().trim().toLowerCase();
        try {
            membersTable.setItems(FXCollections.observableArrayList(
                    paymentService.getAllMembers().stream()
                            .filter(member -> String.valueOf(member.getId()).contains(searchText) ||
                                    member.getName().toLowerCase().contains(searchText))
                            .toList()
            ));
        } catch (SQLException e) {
            showAlert("Erreur", "Impossible de charger les membres.");
            e.printStackTrace();
        }
    }

    @FXML
    private void onSearchButtonClick() {
        onSearch();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}