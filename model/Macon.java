package model;

public class Macon extends Ouvrier {
    private String outils;
    private String materiaux;
    private String engin;

    public Macon(String nom, String matricule, int dureeContratMois, double salaireHoraire,
                 String outils, String materiaux, String engin) {
        super(nom, matricule, "Maçon", dureeContratMois, salaireHoraire);
        this.outils = outils;
        this.materiaux = materiaux;
        this.engin = engin;
    }

    public String getOutils() { return outils; }
    public void setOutils(String outils) { this.outils = outils; }

    public String getMateriaux() { return materiaux; }
    public void setMateriaux(String materiaux) { this.materiaux = materiaux; }

    public String getEngin() { return engin; }
    public void setEngin(String engin) { this.engin = engin; }

    public void poserBrique() {
        System.out.println(getNom() + " pose une brique.");
    }

    public void coulerBeton() {
        System.out.println(getNom() + " coule du béton.");
    }

    public void construireMur() {
        System.out.println(getNom() + " construit un mur.");
    }

    @Override
    public void travailler() {
        poserBrique();
        coulerBeton();
    }
}