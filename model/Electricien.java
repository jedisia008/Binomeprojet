package model;

public class Electricien extends Ouvrier {
    private String outil;
    private String typeInstallation;
    private String stockMateriel;

    public Electricien(String nom, String matricule, int dureeContratMois, double salaireHoraire,
                       String outil, String typeInstallation, String stockMateriel) {
        super(nom, matricule, "Électricien", dureeContratMois, salaireHoraire);
        this.outil = outil;
        this.typeInstallation = typeInstallation;
        this.stockMateriel = stockMateriel;
    }

    public String getOutil() { return outil; }
    public void setOutil(String outil) { this.outil = outil; }

    public String getTypeInstallation() { return typeInstallation; }
    public void setTypeInstallation(String typeInstallation) { this.typeInstallation = typeInstallation; }

    public String getStockMateriel() { return stockMateriel; }
    public void setStockMateriel(String stockMateriel) { this.stockMateriel = stockMateriel; }

    public void testerInstallation() {
        System.out.println(getNom() + " teste l'installation.");
    }

    public void intervenirPanne() {
        System.out.println(getNom() + " intervient sur une panne.");
    }

    public void faireInstallation() {
        System.out.println(getNom() + " réalise une installation.");
    }

    @Override
    public void travailler() {
        testerInstallation();
    }
}