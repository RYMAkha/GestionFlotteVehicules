import model.*;
import services.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        GestionFlotte flotte = new GestionFlotte();

        try {
            flotte.setVehicules(LectureCSV.lireFichier("src/vehicules.csv"));
            System.out.println("Nombre de véhicules chargés : " + flotte.nombreVehicules());
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        Scanner sc = new Scanner(System.in);
        int choix;

        do {

            System.out.println("\n===== GESTION DE FLOTTE DE VÉHICULES =====");
            System.out.println("1. Afficher les véhicules");
            System.out.println("2. Ajouter un véhicule");
            System.out.println("3. Louer un véhicule");
            System.out.println("4. Retourner un véhicule");
            System.out.println("5. Afficher les statistiques");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            choix = sc.nextInt();

            switch (choix) {

                case 1:
                    flotte.afficherVehicules();
                    break;

                case 2:

                    System.out.print("Type (Voiture/Moto/Camion) : ");
                    String type = sc.next();

                    System.out.print("Immatriculation : ");
                    String imm = sc.next();

                    System.out.print("Marque : ");
                    String marque = sc.next();

                    System.out.print("Modèle : ");
                    String modele = sc.next();

                    System.out.print("Année : ");
                    int annee = sc.nextInt();

                    System.out.print("Tarif journalier : ");
                    double tarif = sc.nextDouble();

                    Vehicule v = null;

                    if (type.equalsIgnoreCase("Voiture")) {
                        v = new Voiture(imm, marque, modele, annee, tarif, true);
                    } else if (type.equalsIgnoreCase("Moto")) {
                        v = new Moto(imm, marque, modele, annee, tarif, true);
                    } else if (type.equalsIgnoreCase("Camion")) {
                        v = new Camion(imm, marque, modele, annee, tarif, true);
                    }

                    if (v != null) {
                        flotte.ajouterVehicule(v);
                        System.out.println("Véhicule ajouté avec succès !");
                    } else {
                        System.out.println("Type invalide !");
                    }

                    break;

                case 3:

                    System.out.print("Entrer l'immatriculation : ");
                    String immLouer = sc.next();

                    flotte.louerVehicule(immLouer);

                    break;

                case 4:

                    System.out.print("Entrer l'immatriculation : ");
                    String immRetour = sc.next();

                    flotte.retournerVehicule(immRetour);

                    break;

                case 5:

                    flotte.afficherStatistiques();

                    break;

                case 0:

                    System.out.println("Au revoir !");
                    break;

                default:

                    System.out.println("Choix invalide !");
            }

        } while (choix != 0);

        sc.close();
    }
}