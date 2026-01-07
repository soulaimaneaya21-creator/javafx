package com.gymsystem.service;

import com.gymsystem.dao.impl.PaymentDAO;
import com.gymsystem.dao.impl.MembreDAO;
import com.gymsystem.models.Payment;
import com.gymsystem.models.Membre;
import com.gymsystem.models.Abonnement;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class PaymentService {

    private final PaymentDAO paymentDAO;
    private final MembreDAO membreDAO;
    private final AbonnementService abonnementService;

    // Prix fixe par mois (peut être rendu configurable)
    private static final double PRIX_PAR_MOIS = 100.0;

    public PaymentService() {
        this.paymentDAO = new PaymentDAO();
        this.membreDAO = new MembreDAO();
        this.abonnementService = new AbonnementService();
    }

    /**
     * Récupère tous les membres pour afficher dans la liste des paiements.
     */
    public List<Membre> getAllMembers() throws SQLException {
        return membreDAO.findAll();
    }

    /**
     * Calcule le montant total en fonction de la durée (en mois).
     */
    public double calculateTotalAmount(int durationInMonths) {
        return durationInMonths * PRIX_PAR_MOIS;
    }

    /**
     * Calcule la date d'expiration à partir de la date actuelle + durée.
     */
    public LocalDate calculateDueDate(int durationInMonths) {
        return LocalDate.now().plusMonths(durationInMonths);
    }

    /**
     * Valide un paiement et crée un abonnement associé.
     */
    public void validatePayment(int memberId, int durationInMonths) throws SQLException {
        // Vérifier si le membre existe
        Optional<Membre> memberOpt = membreDAO.findById(memberId);
        if (memberOpt.isEmpty()) {
            throw new IllegalArgumentException("Membre non trouvé avec l'ID : " + memberId);
        }

        Membre member = memberOpt.get();

        // Calculer les valeurs nécessaires
        double amount = calculateTotalAmount(durationInMonths);
        LocalDate now = LocalDate.now();
        LocalDate dueDate = calculateDueDate(durationInMonths);

        // Créer le paiement
        Payment payment = new Payment(memberId, amount, now, dueDate);
        paymentDAO.save(payment);

        // Créer l'abonnement associé
        Abonnement abonnement = new Abonnement(memberId, now, dueDate);
        abonnementService.createAbonnement(memberId, now, dueDate);

        System.out.println("Paiement et abonnement créés pour le membre ID: " + memberId);
    }

    /**
     * Récupère un paiement par son ID.
     */
    public Optional<Payment> getPaymentById(int paymentId) throws SQLException {
        return paymentDAO.findById(paymentId);
    }

    /**
     * Récupère tous les paiements pour affichage ou historique.
     */
    public List<Payment> getAllPayments() throws SQLException {
        return paymentDAO.findAll();
    }
}