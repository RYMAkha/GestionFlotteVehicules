package model;

public class Moto extends Vehicule {

    public Moto(String immatriculation, String marque, String modele,
                int annee, double tarifJournalier, boolean disponible) {

        super(immatriculation, marque, modele, annee, tarifJournalier, disponible);
    }

    @Override
    public double calculerTarifLocation(int jours) {
        return tarifJournalier * jours * 0.9;
    }

    @Override
    public String toString() {
        return "Moto : " + marque + " " + modele +
                " (" + immatriculation + ")";
    }
}