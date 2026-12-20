package DOSSIER;

class CompteBancaire {

    // ===== 1. Attributs (privés) =====
    private String titulaire;
    private double solde;
    private int numeroCompte;
    private String historique;
    private int nombreOperations;

    // ===== 2. Constructeur =====
    CompteBancaire(String titulaire, double solde, int numeroCompte) {
        this.titulaire = titulaire;
        this.solde = solde;
        this.numeroCompte = numeroCompte;
        this.historique = "";
        this.nombreOperations = 0;
    }

    // ===== 3. Méthodes =====

    // Affiche les infos du compte
    void afficherSolde() {
        System.out.println("Titulaire : " + titulaire);
        System.out.println("Numero de compte : " + numeroCompte);
        System.out.println("Solde : " + solde);
        System.out.println("Nombre d'operations : " + nombreOperations);
    }

    // Dépose de l'argent
    void deposer(double montant) {
        if (montant <= 0) {
            System.out.println("Montant invalide !");
        } else {
            solde += montant;
            nombreOperations++;
            historique += "Depot : +" + montant + "\n";
            System.out.println("Depot effectue avec succes !");
        }
    }

    // Retire de l'argent
    void retirer(double montant) {
        if (montant <= 0) {
            System.out.println("Montant invalide !");
        } else if (solde >= montant) {
            solde -= montant;
            nombreOperations++;
            historique += "Retrait : -" + montant + "\n";
            System.out.println("Retrait effectue avec succes !");
        } else {
            System.out.println("Solde insuffisant !");
        }
    }

    // Transfère de l'argent vers un autre compte
    void transferer(CompteBancaire destinataire, double montant) {
        if (montant <= 0 || this.solde < montant) {
            System.out.println("Transfert echoue !");
        } else {
            this.retirer(montant);
            destinataire.deposer(montant);
            System.out.println("Transfert effectue avec succes !");
        }
    }

    // Affiche l'historique des opérations
    void afficherHistorique() {
        if (historique.isEmpty()) {
            System.out.println("Aucune operation effectuee.");
        } else {
            System.out.print(historique);
        }
    }

    // Getter du solde
    double getSolde() {
        return solde;
    }
}

// ===== Classe Main =====
 class Main {
    public static void main(String[] args){

        // 1. Création des deux comptes
        CompteBancaire c1 = new CompteBancaire("Ahmed", 5000, 12345);
        CompteBancaire c2 = new CompteBancaire("Sara", 2000, 67890);

        // 2. Afficher les infos de c1
        c1.afficherSolde();

        // 3. Déposer 1500 sur c1
        c1.deposer(1500);

        // 4. Retirer 2000 de c1
        c1.retirer(2000);

        // 5. Essayer de retirer 10000 de c1 (doit échouer)
        c1.retirer(10000);

        // 6. Essayer de déposer -500 sur c1 (montant invalide)
        c1.deposer(-500);

        // 7. Transférer 3000 de c1 vers c2
        c1.transferer(c2, 3000);

        // 8. Transférer 50000 de c1 vers c2 (doit échouer)
        c1.transferer(c2, 50000);

        // 9. Afficher les infos de c1 et c2
        System.out.println("\n--- Compte c1 ---");
        c1.afficherSolde();
        System.out.println("\n--- Compte c2 ---");
        c2.afficherSolde();

        // 10. Afficher les historiques
        System.out.println("\n--- Historique de Ahmed ---");
        c1.afficherHistorique();

        System.out.println("\n--- Historique de Sara ---");
        c2.afficherHistorique();
    }
}