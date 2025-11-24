package service;

import model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GestionOuvriers {
    private final List<Ouvrier> listeOuvriers = new ArrayList<>();

    // Create
    public void ajouterOuvrier(Ouvrier ouvrier) {
        listeOuvriers.add(ouvrier);
    }

    // Read all
    public List<Ouvrier> listerOuvriers() {
        return new ArrayList<>(listeOuvriers);
    }

    // Read by matricule
    public Optional<Ouvrier> trouverParMatricule(String matricule) {
        return listeOuvriers.stream()
                .filter(o -> o.getMatricule().equalsIgnoreCase(matricule))
                .findFirst();
    }

    // Update: modifier nom, salaire horaire, durée contrat
    public boolean modifierOuvrier(String matricule, String nouveauNom, Double nouveauSalaireHoraire, Integer nouvelleDuree) {
        Optional<Ouvrier> opt = trouverParMatricule(matricule);
        if (opt.isPresent()) {
            Ouvrier o = opt.get();
            if (nouveauNom != null) o.setNom(nouveauNom);
            if (nouveauSalaireHoraire != null) o.changerSalaireHoraire(nouveauSalaireHoraire);
            if (nouvelleDuree != null) o.setDureeContratMois(nouvelleDuree);
            return true;
        }
        return false;
    }

    // Delete
    public boolean supprimerOuvrier(String matricule) {
        Optional<Ouvrier> opt = trouverParMatricule(matricule);
        if (opt.isPresent()) {
            listeOuvriers.remove(opt.get());
            return true;
        }
        return false;
    }
}