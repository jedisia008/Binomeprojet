package model;

public class Plombier extends Ouvrier {
    private String materiauxTravail;
    private String equipement;
    private String pieces;

    public Plombier(String nom, String matricule, int dureeContratMois, double salaireHoraire,
                    String materiauxTravail, String equipement, String pieces) {
        super(nom, matricule, "Plombier", dureeContratMois, salaireHoraire);
        this.materiauxTravail = materiauxTravail;
        this.equipement = equipement;
        this.pieces = pieces;
    }

    public String getMateriauxTravail() { return materiauxTravail; }
    public void setMateriauxTravail(String materiauxTravail) { this.materiauxTravail = materiauxTravail; }

    public String getEquipement() { return equipement; }
    public void setEquipement(String equipement) { this.equipement = equipement; }

    public String getPieces() { return pieces; }
    public void setPieces(String pieces) { this.pieces = pieces; }

    public void installationCanalisation() {
        System.out.println(getNom() + " installe la canalisation.");
    }

    public void reparerFuite() {
        System.out.println(getNom() + " répare une fuite.");
    }

    public void installationSanitaire() {
        System.out.println(getNom() + " installe un équipement sanitaire.");
    }

    @Override
    public void travailler() {
        installationCanalisation();
    }
}