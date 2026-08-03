package model;

import interfaces.Louable;
import interfaces.Entretenable;

public abstract class Vehicule implements Louable, Entretenable {

    protected String immatriculation;
    protected String marque;
    protected String modele;
    protected int annee;
    protected double tarifJournalier;
    protected boolean disponible;

    public Vehicule(String immatriculation, String marque, String modele,
                    int annee, double tarifJournalier, boolean disponible) {

        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.tarifJournalier = tarifJournalier;
        this.disponible = disponible;
    }

    @Override
    public void louer() {
        disponible = false;
    }

    @Override
    public void retourner() {
        disponible = true;
    }

    @Override
    public void effectuerEntretien() {
        System.out.println("Entretien effectué pour " + immatriculation);
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public int getAnnee() {
        return annee;
    }

    public double getTarifJournalier() {
        return tarifJournalier;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public double calculerTarifLocation(int jours) {
        return tarifJournalier * jours;
    }

    @Override
    public String toString() {
        return marque + " " + modele +
                " (" + immatriculation + ")";
    }
}





