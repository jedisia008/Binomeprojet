package model;

public abstract class Ouvrier {
    private String nom;
    private String matricule;
    private String specialite;
    private int dureeContratMois;
    private double salaireHoraire;
    private double salaireMensuel;
    private int heuresTravaillees;

    public Ouvrier(String nom, String matricule, String specialite, int dureeContratMois, double salaireHoraire) {
        this.nom = nom;
        this.matricule = matricule;
        this.specialite = specialite;
        this.dureeContratMois = dureeContratMois;
        this.salaireHoraire = salaireHoraire;
        this.heuresTravaillees = 0;
        calculerSalaireMensuel();
    }

    // Encapsulation : getters / setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    public int getDureeContratMois() { return dureeContratMois; }
    public void setDureeContratMois(int dureeContratMois) { this.dureeContratMois = dureeContratMois; }

    public double getSalaireHoraire() { return salaireHoraire; }
    public void setSalaireHoraire(double salaireHoraire) {
        this.salaireHoraire = salaireHoraire;
        calculerSalaireMensuel();
    }

    public double getSalaireMensuel() { return salaireMensuel; }

    public int getHeuresTravaillees() { return heuresTravaillees; }
    public void setHeuresTravaillees(int heuresTravaillees) {
        this.heuresTravaillees = heuresTravaillees;
        calculerSalaireMensuel();
    }

    // Méthodes communes
    public void calculerSalaireMensuel() {
        // hypothèse: 4 semaines * 40h = 160h par mois si heuresTravaillees == 0
        int baseHeures = (heuresTravaillees == 0) ? 160 : heuresTravaillees;
        this.salaireMensuel = salaireHoraire * baseHeures;
    }

    public void afficherSalaire() {
        System.out.printf("Ouvrier: %s | Matricule: %s | Salaire mensuel: %.2f%n", nom, matricule, salaireMensuel);
    }

    public void changerSalaireHoraire(double nouveauSalaireHoraire) {
        setSalaireHoraire(nouveauSalaireHoraire);
    }

    public void renouvelerContrat(int moisAjouter) {
        this.dureeContratMois += moisAjouter;
    }

    public void resilierContrat() {
        this.dureeContratMois = 0;
    }

    // Méthode abstraite représentant le travail spécifique ; polymorphisme
    public abstract void travailler();
}