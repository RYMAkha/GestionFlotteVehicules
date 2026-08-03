package services;

import exceptions.DonneeInvalideException;
import model.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class LectureCSV {

    public static ArrayList<Vehicule> lireFichier(String fichier)
            throws IOException, DonneeInvalideException {

        ArrayList<Vehicule> liste = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(fichier));

        String ligne;

        // Ignore l'entête
        br.readLine();

        while ((ligne = br.readLine()) != null) {

            if (ligne.trim().isEmpty()) {
                continue;
            }

            String[] d = ligne.split(",");

            if (d.length < 7) {
                continue;
            }

            String type = d[0].trim();
            String immatriculation = d[1].trim();
            String marque = d[2].trim();
            String modele = d[3].trim();
            int annee = Integer.parseInt(d[4].trim());
            double tarif = Double.parseDouble(d[5].trim());
            boolean disponible = Boolean.parseBoolean(d[6].trim());

            if (tarif < 0) {
                throw new DonneeInvalideException("Tarif invalide : " + tarif);
            }

            Vehicule v = null;

            switch (type) {
                case "Voiture":
                    v = new Voiture(immatriculation, marque, modele, annee, tarif, disponible);
                    break;

                case "Moto":
                    v = new Moto(immatriculation, marque, modele, annee, tarif, disponible);
                    break;

                case "Camion":
                    v = new Camion(immatriculation, marque, modele, annee, tarif, disponible);
                    break;

                default:
                    System.out.println("Type inconnu : " + type);
            }

            if (v != null) {
                liste.add(v);
            }
        }

        br.close();
        return liste;
    }
}