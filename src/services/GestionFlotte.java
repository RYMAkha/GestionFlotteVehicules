package services;

import model.Vehicule;
import java.util.ArrayList;

public class GestionFlotte {

    private ArrayList<Vehicule> vehicules;

    public GestionFlotte() {
        vehicules = new ArrayList<>();
    }

    public void setVehicules(ArrayList<Vehicule> vehicules) {
        this.vehicules = vehicules;
    }

    public ArrayList<Vehicule> getVehicules() {
        return vehicules;
    }

    public void ajouterVehicule(Vehicule vehicule) {
        vehicules.add(vehicule);
    }

    public void afficherVehicules() {
        for (Vehicule v : vehicules) {
            System.out.println(v);
        }
    }

    public Vehicule rechercherVehicule(String immatriculation) {
        for (Vehicule v : vehicules) {
            if (v.getImmatriculation().equalsIgnoreCase(immatriculation)) {
                return v;
            }
        }
        return null;
    }

    public void louerVehicule(String immatriculation) {
        Vehicule v = rechercherVehicule(immatriculation);

        if (v != null && v.isDisponible()) {
            v.louer();
            System.out.println("Véhicule loué.");
        } else {
            System.out.println("Véhicule introuvable ou indisponible.");
        }
    }

    public void retournerVehicule(String immatriculation) {
        Vehicule v = rechercherVehicule(immatriculation);

        if (v != null) {
            v.retourner();
            System.out.println("Véhicule retourné.");
        } else {
            System.out.println("Véhicule introuvable.");
        }
    }

    public int nombreVehicules() {
        return vehicules.size();
    }

    public int vehiculesDisponibles() {
        int compteur = 0;

        for (Vehicule v : vehicules) {
            if (v.isDisponible()) {
                compteur++;
            }
        }

        return compteur;
    }

    public void afficherStatistiques() {
        System.out.println("===== STATISTIQUES =====");
        System.out.println("Nombre total : " + nombreVehicules());
        System.out.println("Disponibles : " + vehiculesDisponibles());
    }
}