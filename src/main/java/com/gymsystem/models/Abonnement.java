package com.gymsystem.models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;

import java.time.LocalDate;

public class Abonnement {

    private final IntegerProperty subscriptionId;
    private final IntegerProperty memberId;
    private final ObjectProperty<LocalDate> dateDebut;
    private final ObjectProperty<LocalDate> dateFin;

    public Abonnement(int subscriptionId, int memberId, LocalDate dateDebut, LocalDate dateFin) {
        this.subscriptionId = new SimpleIntegerProperty(subscriptionId);
        this.memberId = new SimpleIntegerProperty(memberId);
        this.dateDebut = new SimpleObjectProperty<>(dateDebut);
        this.dateFin = new SimpleObjectProperty<>(dateFin);
    }
    public Abonnement(int memberId, LocalDate dateDebut, LocalDate dateFin) {
        this(0, memberId, dateDebut, dateFin); // Valeur par défaut pour subscriptionId (0)
    }
    public int getSubscriptionId() {
        return subscriptionId.get();
    }

    public void setSubscriptionId(int subscriptionId) {
        this.subscriptionId.set(subscriptionId);
    }

    public IntegerProperty subscriptionIdProperty() {
        return subscriptionId;
    }

    public int getMemberId() {
        return memberId.get();
    }

    public void setMemberId(int memberId) {
        this.memberId.set(memberId);
    }

    public IntegerProperty memberIdProperty() {
        return memberId;
    }

    public LocalDate getDateDebut() {
        return dateDebut.get();
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut.set(dateDebut);
    }

    public ObjectProperty<LocalDate> dateDebutProperty() {
        return dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin.get();
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin.set(dateFin);
    }

    public ObjectProperty<LocalDate> dateFinProperty() {
        return dateFin;
    }
}