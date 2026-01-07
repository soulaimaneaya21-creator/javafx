package com.gymsystem.models;

import javafx.beans.property.*;
import java.time.LocalDate;

public class Payment {
    private final IntegerProperty paymentId;
    private final IntegerProperty memberId;
    private final DoubleProperty amount;
    private final ObjectProperty<LocalDate> date;
    private final ObjectProperty<LocalDate> dueDate;

    // Constructeur complet avec paymentId
    public Payment(int paymentId, int memberId, double amount, LocalDate date, LocalDate dueDate) {
        this.paymentId = new SimpleIntegerProperty(paymentId);
        this.memberId = new SimpleIntegerProperty(memberId);
        this.amount = new SimpleDoubleProperty(amount);
        this.date = new SimpleObjectProperty<>(date);
        this.dueDate = new SimpleObjectProperty<>(dueDate);
    }

    // Constructeur sans paymentId (pour les nouveaux paiements)
    public Payment(int memberId, double amount, LocalDate date, LocalDate dueDate) {
        this(0, memberId, amount, date, dueDate); // paymentId est initialisé à 0 par défaut
    }

    // Getters and Setters
    public int getPaymentId() { return paymentId.get(); }
    public IntegerProperty paymentIdProperty() { return paymentId; }
    public void setPaymentId(int paymentId) { this.paymentId.set(paymentId); }

    public int getMemberId() { return memberId.get(); }
    public IntegerProperty memberIdProperty() { return memberId; }
    public void setMemberId(int memberId) { this.memberId.set(memberId); }

    public double getAmount() { return amount.get(); }
    public DoubleProperty amountProperty() { return amount; }
    public void setAmount(double amount) { this.amount.set(amount); }

    public LocalDate getDate() { return date.get(); }
    public ObjectProperty<LocalDate> dateProperty() { return date; }
    public void setDate(LocalDate date) { this.date.set(date); }

    public LocalDate getDueDate() { return dueDate.get(); }
    public ObjectProperty<LocalDate> dueDateProperty() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate.set(dueDate); }
}