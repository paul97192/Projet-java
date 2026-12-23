/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package projetjava;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/**
 *
 * @author paulf
 */
public class ProjetJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Commit 1 : structure de base
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> notes = new ArrayList<>();
        System.out.println("=== Gestionnaire de notes ===");

        // Commit 2 : menu, ajout et affichage
        String choix = "";
        while (!choix.equals("0")) {
            System.out.println("\n1. Ajouter une note");
            System.out.println("2. Afficher les notes");
            System.out.println("3. Calculer la moyenne");        // commit 3
            System.out.println("4. Meilleure et moins bonne");   // commit 4
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextLine();

            if (choix.equals("1")) {
                System.out.print("Note : ");
                // Commit 5 : vérification de la saisie
                // (au commit 2, mettez seulement :
                //  notes.add(Double.parseDouble(sc.nextLine())); )
                try {
                    double note = Double.parseDouble(sc.nextLine().replace(",", "."));
                    if (note >= 0 && note <= 20) {
                        notes.add(note);
                    } else {
                        System.out.println("La note doit être entre 0 et 20.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Saisie invalide.");
                }

            } else if (choix.equals("2")) {
                System.out.println(notes);

            // Commit 3 : moyenne
            } else if (choix.equals("3")) {
                if (notes.isEmpty()) {
                    System.out.println("Aucune note.");
                } else {
                    double somme = 0;
                    for (double n : notes) {
                        somme += n;
                    }
                    System.out.printf("Moyenne : %.2f%n", somme / notes.size());
                }

            // Commit 4 : maximum et minimum
            } else if (choix.equals("4")) {
                if (notes.isEmpty()) {
                    System.out.println("Aucune note.");
                } else {
                    System.out.println("Meilleure : " + Collections.max(notes));
                    System.out.println("Moins bonne : " + Collections.min(notes));
                }
            }
        }
    }
}