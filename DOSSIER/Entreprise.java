package DOSSIER;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Classe de base représentant un employé.
 * Contient les informations communes : nom, prénom et salaire de base.
 */
class Employe {
    private String Nom;
    private String Prenom;
    public double SalaireBase;

    public Employe(String Nom, String Prenom, double SalaireBase) {
        this.Nom = Nom;
        this.Prenom = Prenom;
        this.SalaireBase = SalaireBase;
    }

    public String getNom() {
        return Nom;
    }

    //  Le setter doit recevoir un paramètre (le nouveau nom)
    public void setNom(String Nom) {
        this.Nom = Nom;
    }

    public String getPrenom() {
        return Prenom;
    }

    //  Le setter doit recevoir un paramètre
    public void setPrenom(String Prenom) {
        this.Prenom = Prenom;
    }

    public double getSalaireBase() {
        return SalaireBase;
    }

    // Le setter doit recevoir un paramètre + validation du salaire
    public void setSalaireBase(double SalaireBase) {
        if (SalaireBase <= 0) {
            System.out.println("Salaire Invalid ...! ");
            return; // on n'assigne pas un salaire invalide
        }
        this.SalaireBase = SalaireBase;
    }

    @Override
    public String toString() {
        return Nom + " " + Prenom + " (Salaire : " + SalaireBase + " DH)";
    }

    // Ajout d'un espace manquant après "employe"
    public String sePresenter() {
        return "Je suis un employe " + Nom + " " + Prenom;
    }

    public double calculerSalaire() {
        return SalaireBase;
    }
}

/**
 * Développeur : héritage d'Employe + nombre de projets.
 * Le salaire final = salaire de base + (nbProjets * 500)
 */
class Devloppeur extends Employe {
    private int nbProjets;

    public Devloppeur(String Nom, String Prenom, double SalaireBase, int nbProjets) {
        super(Nom, Prenom, SalaireBase);
        this.nbProjets = nbProjets;
    }

    public int getNbProjets() {
        return nbProjets;
    }

    //  Le setter doit recevoir un paramètre
    public void setNbProjets(int nbProjets) {
        this.nbProjets = nbProjets;
    }

    @Override
    public double calculerSalaire() {
        // Bonus de 500 DH par projet
        return SalaireBase + nbProjets * 500;
    }

    /**
     * Détermine le niveau du développeur selon le nombre de projets.
     */
    public String niveau() {
        if (nbProjets >= 10) {
            return "Senior";
        } else if (nbProjets >= 5) {
            return "Confirmé";
        } else if (nbProjets >= 2) {
            return "Junior";
        } else {
            return "Débutant";
        }
    }

    //  Affiche maintenant le salaire CALCULÉ (avec bonus) au lieu du salaire de base
    @Override
    public String toString() {
        return getNom() + " " + getPrenom()
                + " (Salaire : " + calculerSalaire() + " DH) "
                + niveau();
    }

    @Override
    public String sePresenter() {
        return "Je suis un développeur";
    }
}

/**
 * Manager : héritage d'Employe + département et prime.
 * Le salaire final = salaire de base + prime
 */
class Manager extends Employe {
    private String departement;
    private double prime;

    public Manager(String Nom, String Prenom, double SalaireBase, String departement, double prime) {
        super(Nom, Prenom, SalaireBase);
        this.departement = departement;
        this.prime = prime;
    }

    @Override
    public double calculerSalaire() {
        return SalaireBase + prime;
    }

    @Override
    public String toString() {
        return "Je suis le manager du département : " + departement;
    }

    @Override
    public String sePresenter() {
        return "Je suis le manager du département : " + departement;
    }
}

/**
 * Classe principale contenant le programme.
 */
public class Entreprise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Liste des développeurs
        ArrayList<Devloppeur> developpeurs = new ArrayList<>();
        developpeurs.add(new Devloppeur("Midqy", "Alaeddine", 1745000, 15));
        developpeurs.add(new Devloppeur("Houda", "Anware", 85000, 25));
        developpeurs.add(new Devloppeur("Reda", "Omare", 105400, 5));
        developpeurs.add(new Devloppeur("Talhi", "Mohammed", 1754000, 5));
        developpeurs.add(new Devloppeur("Elouadi", "Adam", 100456530, 5));

        // Affichage de tous les développeurs
        System.out.println("=== Liste des développeurs ===");
        for (int i = 0; i < developpeurs.size(); i++) {
            System.out.println(developpeurs.get(i));
        }

        // FIX: Calcul correct de la moyenne
        // Avant : on écrasait la variable à chaque tour → seul le dernier salaire restait
        // Maintenant : on additionne tous les salaires puis on divise
        double sommeSalaires = 0;
        for (Devloppeur e : developpeurs) {
            sommeSalaires += e.calculerSalaire(); // accumulation
        }
        double moyenne = sommeSalaires / developpeurs.size();
        System.out.println("\nSalaire moyen est : " + moyenne + " DH");

        // Recherche d'un développeur par nom
        System.out.print("Entrez un nom à rechercher : ");
        String nomCherche = sc.nextLine();

        boolean trouve = false;
        int i = 0;
        while (i < developpeurs.size() && !trouve) {
            if (developpeurs.get(i).getNom().equalsIgnoreCase(nomCherche)) {
                trouve = true;
            }
            i++;
        }

        if (trouve) {
            System.out.println("TROUVÉ ...!");
        } else {
            System.out.println("Introuvable ...!");
        }

        // Recherche du mieux payé + comptage des Senior
        Devloppeur meilleure = developpeurs.get(0);
        int nbSenior = 0;

        for (Devloppeur r : developpeurs) {
            if (r.calculerSalaire() > meilleure.calculerSalaire()) {
                meilleure = r;
            }
            if (r.niveau().equals("Senior")) {
                nbSenior++;
            }
        }

        System.out.println("\nMieux payé : " + meilleure);
        System.out.println("Nombre de Senior : " + nbSenior);

        // Démonstration du polymorphisme
        ArrayList<Employe> employes = new ArrayList<>();
        employes.addAll(developpeurs); // les développeurs sont aussi des Employe
        employes.add(new Manager("Chraibi", "Nadia", 8000, "Informatique", 3000));
        employes.add(new Manager("Berrada", "Hamza", 7500, "Finance", 2500));

        System.out.println("\n=== Polymorphisme ===");
        for (Employe e : employes) {
            // sePresenter() et calculerSalaire() sont appelés selon le type réel de l'objet
            System.out.println(e.sePresenter() + " " + e.getNom() + " -> salaire : " + e.calculerSalaire() + " DH");
        }
         int choix;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Afficher");
            System.out.println("2. Salaire moyen");
            System.out.println("3. Meilleur salaire");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();

            switch (choix) {
                case 1:
                    for (Devloppeur d : developpeurs) {
                        System.out.println(d);
                    }
                    break;
                case 2:
                    double s = 0;
                    for (Devloppeur d : developpeurs) {
                        s += d.calculerSalaire();
                    }
                    System.out.println("Salaire moyen : " + (s / developpeurs.size()) + " DH");
                    break;
                case 3:
                    Devloppeur best = developpeurs.get(0);
                    for (Devloppeur d : developpeurs) {
                        if (d.calculerSalaire() > best.calculerSalaire()) {
                            best = d;
                        }
                    }
                    System.out.println("Meilleur salaire : " + best);
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide");
            }
        } while (choix != 0);
        sc.close();
    }
}