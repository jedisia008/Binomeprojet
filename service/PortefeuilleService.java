package service;

import model.Ouvrier;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class PortefeuilleService {
    // Simule un portefeuille mobile simple pour chaque matricule
    private final Map<String, Double> comptes = new HashMap<>();

    public void creerComptePour(Ouvrier ouvrier) {
        comptes.putIfAbsent(ouvrier.getMatricule(), 0.0);
    }

    public Optional<Double> solde(String matricule) {
        if (comptes.containsKey(matricule)) {
            return Optional.of(comptes.get(matricule));
        }
        return Optional.empty();
    }

    public boolean verserSalaire(String matricule, double montant) {
        if (montant <= 0) return false;
        if (!comptes.containsKey(matricule)) return false;
        comptes.put(matricule, comptes.get(matricule) + montant);
        return true;
    }

    public boolean retirer(String matricule, double montant) {
        if (montant <= 0) return false;
        if (!comptes.containsKey(matricule)) return false;
        double solde = comptes.get(matricule);
        if (solde < montant) return false;
        comptes.put(matricule, solde - montant);
        return true;
    }

    public boolean transférer(String emetteur, String destinataire, double montant) {
        if (montant <= 0) return false;
        if (!comptes.containsKey(emetteur) || !comptes.containsKey(destinataire)) return false;
        double soldeEmetteur = comptes.get(emetteur);
        if (soldeEmetteur < montant) return false;
        comptes.put(emetteur, soldeEmetteur - montant);
        comptes.put(destinataire, comptes.get(destinataire) + montant);
        return true;
    }
}
