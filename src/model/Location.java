package model;

public class Location {

    private Vehicule vehicule;

    private String nomClient;

    private int nombreJours;

    public Location(Vehicule vehicule, String nomClient, int nombreJours) {

        this.vehicule = vehicule;

        this.nomClient = nomClient;

        this.nombreJours = nombreJours;

    }

    public Vehicule getVehicule() {

        return vehicule;

    }

    public String getNomClient() {

        return nomClient;

    }

    public int getNombreJours() {

        return nombreJours;

    }

    public double calculerPrixTotal() {

        return nombreJours * 50.0;

    }

}







