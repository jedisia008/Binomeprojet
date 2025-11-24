package app;


import model.*;
import service.*;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ApplicationChantier {
    private static final GestionOuvriers gestion = new GestionOuvriers();
    private static final PortefeuilleService portefeuille = new PortefeuilleService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Partie "vide" pour exécution: on démarre le menu interactif
        demarrerMenu();
    }

    private static void demarrerMenu() {
        boolean continuer = true;
        while (continuer) {
            afficherMenuPrincipal();
            String choix = scanner.nextLine().trim();
            switch (choix) {
                case "1": creerOuvrier(); break;
                case "2": listerOuvriers(); break;
                case "3": modifierOuvrier(); break;
                case "4": supprimerOuvrier(); break;
                case "5": operationsPortefeuille(); break;
                case "0": continuer = false; break;
                default: System.out.println("Choix invalide."); break;
            }
        }
        System.out.println("Fin de l'application. Au revoir.");
    }

    private static void afficherMenuPrincipal() {
        System.out.println("\n--- Gestion des ouvriers ---");
        System.out.println("1 - Créer un ouvrier");
        System.out.println("2 - Lister les ouvriers");
        System.out.println("3 - Modifier un ouvrier");
        System.out.println("4 - Supprimer un ouvrier");
        System.out.println("5 - Portefeuille (verser/retirer/transférer)");
        System.out.println("0 - Quitter");
        System.out.print("Votre choix : ");
    }

    private static void creerOuvrier() {
        System.out.print("Type (1=Maçon,2=Menuisier,3=Électricien,4=Plombier): ");
        String type = scanner.nextLine().trim();
        System.out.print("Nom: ");
        String nom = scanner.nextLine().trim();
        System.out.print("Matricule: ");
        String matricule = scanner.nextLine().trim();
        System.out.print("Durée contrat (mois): ");
        int duree = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Salaire horaire: ");
        double salaireHoraire = Double.parseDouble(scanner.nextLine().trim());

        Ouvrier o = null;
        switch (type) {
            case "1":
                System.out.print("Outils: "); String outils = scanner.nextLine().trim();
                System.out.print("Matériaux: "); String materiaux = scanner.nextLine().trim();
                System.out.print("Engin: "); String engin = scanner.nextLine().trim();
                o = new Macon(nom, matricule, duree, salaireHoraire, outils, materiaux, engin);
                break;
            case "2":
                System.out.print("Machine utilisée: "); String machine = scanner.nextLine().trim();
                System.out.print("Atelier: "); String atelier = scanner.nextLine().trim();
                System.out.print("Outil: "); String outil = scanner.nextLine().trim();
                o = new Menuisier(nom, matricule, duree, salaireHoraire, machine, atelier, outil);
                break;
            case "3":
                System.out.print("Outil: "); String outilE = scanner.nextLine().trim();
                System.out.print("Type d'installation: "); String typeInst = scanner.nextLine().trim();
                System.out.print("Stock matériel: "); String stock = scanner.nextLine().trim();
                o = new Electricien(nom, matricule, duree, salaireHoraire, outilE, typeInst, stock);
                break;
            case "4":
                System.out.print("Matériaux de travail: "); String mat = scanner.nextLine().trim();
                System.out.print("Équipement: "); String equip = scanner.nextLine().trim();
                System.out.print("Pièces: "); String pieces = scanner.nextLine().trim();
                o = new Plombier(nom, matricule, duree, salaireHoraire, mat, equip, pieces);
                break;
            default:
                System.out.println("Type inconnu.");
                return;
        }

        gestion.ajouterOuvrier(o);
        portefeuille.creerComptePour(o);
        System.out.println("Ouvrier créé et compte portefeuille initialisé.");
    }

    private static void listerOuvriers() {
        List<Ouvrier> liste = gestion.listerOuvriers();
        if (liste.isEmpty()) {
            System.out.println("Aucun ouvrier enregistré.");
            return;
        }
        for (Ouvrier o : liste) {
            System.out.printf("Nom: %s | Matricule: %s | Spécialité: %s | Durée: %d mois | Salaire mensuel: %.2f%n",
                    o.getNom(), o.getMatricule(), o.getSpecialite(), o.getDureeContratMois(), o.getSalaireMensuel());
        }
    }

    private static void modifierOuvrier() {
        System.out.print("Matricule de l'ouvrier à modifier: ");
        String matricule = scanner.nextLine().trim();
        Optional<Ouvrier> opt = gestion.trouverParMatricule(matricule);
        if (!opt.isPresent()) {
            System.out.println("Ouvrier non trouvé.");
            return;
        }
        System.out.print("Nouveau nom (laisser vide pour ne pas changer): ");
        String nouveauNom = scanner.nextLine().trim();
        System.out.print("Nouveau salaire horaire (laisser vide pour ne pas changer): ");
        String sSalaire = scanner.nextLine().trim();
        System.out.print("Nouvelle durée contrat en mois (laisser vide pour ne pas changer): ");
        String sDuree = scanner.nextLine().trim();

        Double nouveauSalaire = sSalaire.isEmpty() ? null : Double.parseDouble(sSalaire);
        Integer nouvelleDuree = sDuree.isEmpty() ? null : Integer.parseInt(sDuree);
        boolean ok = gestion.modifierOuvrier(matricule, nouveauNom.isEmpty() ? null : nouveauNom, nouveauSalaire, nouvelleDuree);
        System.out.println(ok ? "Modification effectuée." : "Échec de la modification.");
    }

    private static void supprimerOuvrier() {
        System.out.print("Matricule de l'ouvrier à supprimer: ");
        String matricule = scanner.nextLine().trim();
        boolean ok = gestion.supprimerOuvrier(matricule);
        System.out.println(ok ? "Ouvrier supprimé." : "Ouvrier introuvable.");
    }

    private static void operationsPortefeuille() {
        System.out.println("\n--- Portefeuille ---");
        System.out.println("1 - Consulter solde");
        System.out.println("2 - Verser salaire");
        System.out.println("3 - Retirer");
        System.out.println("4 - Transférer");
        System.out.print("Choix: ");
        String choix = scanner.nextLine().trim();
        switch (choix) {
            case "1":
                System.out.print("Matricule: "); String m1 = scanner.nextLine().trim();
                Optional<Double> solde = portefeuille.solde(m1);
                System.out.println(solde.map(s -> "Solde: " + s).orElse("Compte introuvable."));
                break;
            case "2":
                System.out.print("Matricule: "); String m2 = scanner.nextLine().trim();
                System.out.print("Montant à verser: "); double montant = Double.parseDouble(scanner.nextLine().trim());
                boolean v = portefeuille.verserSalaire(m2, montant);
                System.out.println(v ? "Versement effectué." : "Échec du versement.");
                break;
            case "3":
                System.out.print("Matricule: "); String m3 = scanner.nextLine().trim();
                System.out.print("Montant à retirer: "); double montantR = Double.parseDouble(scanner.nextLine().trim());
                boolean r = portefeuille.retirer(m3, montantR);
                System.out.println(r ? "Retrait effectué." : "Échec du retrait.");
                break;
            case "4":
                System.out.print("Matricule émetteur: "); String em = scanner.nextLine().trim();
                System.out.print("Matricule destinataire: "); String de = scanner.nextLine().trim();
                System.out.print("Montant: "); double mt = Double.parseDouble(scanner.nextLine().trim());
                boolean t = portefeuille.transférer(em, de, mt);
                System.out.println(t ? "Transfert effectué." : "Échec du transfert.");
                break;
            default:
                System.out.println("Choix invalide.");
                break;
        }
    }
}

