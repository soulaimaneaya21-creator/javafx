// src/main/java/com/gymsystem/models/Coach.java
package com.gymsystem.models;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Coach {
    private final SimpleIntegerProperty id;
    private final SimpleStringProperty name;
    private final SimpleStringProperty address;
    private final SimpleStringProperty phoneNumber;
    private final SimpleStringProperty gender;
    private final SimpleStringProperty status;

    public Coach(int id, String name, String address, String phoneNumber, String gender, String status) {
        this.id = new SimpleIntegerProperty(id);
        this.name = new SimpleStringProperty(name);
        this.address = new SimpleStringProperty(address);
        this.phoneNumber = new SimpleStringProperty(phoneNumber);
        this.gender = new SimpleStringProperty(gender);
        this.status = new SimpleStringProperty(status);
    }

    // Getters
    public int getId() { return id.get(); }
    public String getName() { return name.get(); }
    public String getAddress() { return address.get(); }
    public String getPhoneNumber() { return phoneNumber.get(); } // ✅ Méthode ajoutée
    public String getGender() { return gender.get(); }
    public String getStatus() { return status.get(); }

    // Property getters (for TableView)
    public SimpleIntegerProperty idProperty() { return id; }
    public SimpleStringProperty nameProperty() { return name; }
    public SimpleStringProperty addressProperty() { return address; }
    public SimpleStringProperty phoneProperty() { return phoneNumber; }
    public SimpleStringProperty genderProperty() { return gender; }
    public SimpleStringProperty statusProperty() { return status; }

    // Méthodes du cahier des charges
    public String getFullName() {
        return name.get();
    }

    public boolean isAvailable() {
        return "ACTIVE".equals(status.get());
    }
}