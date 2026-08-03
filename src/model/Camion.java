package model;

public class Camion extends Vehicule {

    public Camion(String immatriculation, String marque, String modele,
                  int annee, double tarifJournalier, boolean disponible) {

        super(immatriculation, marque, modele, annee, tarifJournalier, disponible);
    }

    @Override
    public double calculerTarifLocation(int jours) {
        return tarifJournalier * jours * 1.2;
    }

    @Override
    public String toString() {
        return "Camion : " + marque + " " + modele +
                " (" + immatriculation + ")";
    }
}

