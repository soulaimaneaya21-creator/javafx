package com.gymsystem.utils;

import com.gymsystem.models.Membre;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Utilitaire pour lire/écrire les membres au format CSV.
 * Adapté à la table `members` de la base `gym_management1` :
 * - member_id, name, address, phone_number, gender, status
 */
public class CsvUtil {

    /**
     * Lit les membres depuis un fichier CSV.
     * Format attendu (en-tête obligatoire) :
     * member_id,name,address,phone_number,gender,status
     */
    public static List<Membre> lireMembres(String cheminFichier) {
        List<Membre> membres = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(
                        new FileInputStream(cheminFichier), StandardCharsets.UTF_8))) {

            String ligne;
            boolean premiereLigne = true;

            while ((ligne = br.readLine()) != null) {
                if (premiereLigne) {
                    premiereLigne = false;
                    continue; // Ignorer l'en-tête
                }

                String[] champs = ligne.split(",");
                if (champs.length >= 6) {
                    int id = Integer.parseInt(champs[0].trim());
                    String name = champs[1].trim();
                    String address = champs[2].trim();
                    String phoneNumber = champs[3].trim();
                    String gender = champs[4].trim();
                    String status = champs[5].trim();

                    membres.add(new Membre(id, name, address, phoneNumber, gender, status));
                } else {
                    System.err.println("Ligne CSV ignorée (format invalide) : " + ligne);
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier CSV : " + e.getMessage());
            e.printStackTrace();
        }
        return membres;
    }

    /**
     * Écrit la liste des membres dans un fichier CSV.
     * Format produit :
     * member_id,name,address,phone_number,gender,status
     */
    public static void ecrireMembres(String cheminFichier, List<Membre> membres) {
        try (PrintWriter writer = new PrintWriter(
                new OutputStreamWriter(
                        new FileOutputStream(cheminFichier), StandardCharsets.UTF_8))) {

            // En-tête
            writer.println("member_id,name,address,phone_number,gender,status");

            // Données
            for (Membre m : membres) {
                writer.printf("%d,\"%s\",\"%s\",\"%s\",\"%s\",\"%s\"%n",
                        m.getId(),
                        escapeCsvField(m.getName()),
                        escapeCsvField(m.getAddress()),
                        escapeCsvField(m.getPhoneNumber()),
                        escapeCsvField(m.getGender()),
                        escapeCsvField(m.getStatus())
                );
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture du fichier CSV : " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Échappe les champs CSV contenant des virgules, guillemets ou retours à la ligne.
     */
    private static String escapeCsvField(String field) {
        if (field == null) return "";
        if (field.contains(",") || field.contains("\"") || field.contains("\n")) {
            return "\"" + field.replace("\"", "\"\"") + "\"";
        }
        return field;
    }
}