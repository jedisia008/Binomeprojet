package model;

public class Menuisier extends Ouvrier {
    private String machineUtilisee;
    private String atelier;
    private String outil;

    public Menuisier(String nom, String matricule, int dureeContratMois, double salaireHoraire,
                     String machineUtilisee, String atelier, String outil) {
        super(nom, matricule, "Menuisier", dureeContratMois, salaireHoraire);
        this.machineUtilisee = machineUtilisee;
        this.atelier = atelier;
        this.outil = outil;
    }

    public String getMachineUtilisee() { return machineUtilisee; }
    public void setMachineUtilisee(String machineUtilisee) { this.machineUtilisee = machineUtilisee; }

    public String getAtelier() { return atelier; }
    public void setAtelier(String atelier) { this.atelier = atelier; }

    public String getOutil() { return outil; }
    public void setOutil(String outil) { this.outil = outil; }

    public void decouperMateriaux() {
        System.out.println(getNom() + " découpe des matériaux.");
    }

    public void assemblerPieces() {
        System.out.println(getNom() + " assemble les pièces.");
    }

    public void poncerSurface() {
        System.out.println(getNom() + " ponce la surface.");
    }

    public void fabriquerMeuble() {
        System.out.println(getNom() + " fabrique un meuble.");
    }

    @Override
    public void travailler() {
        decouperMateriaux();
        assemblerPieces();
    }
}