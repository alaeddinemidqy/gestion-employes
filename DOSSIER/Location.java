package DOSSIER;
class Vehicule {

    String marque;
    int vitesse;

    // Constructeur
    Vehicule(String marque, int vitesse) {
        this.marque = marque;
        this.vitesse = vitesse;
    }

    // Afficher les informations
    void afficherInformations() {
        System.out.println("Marque : " + marque);
        System.out.println("Vitesse : " + vitesse);
    }

    // Demarrer le vehicule
    void demarrer() {
        System.out.println("Le vehicule demarre");
    }
}
class Voiture extends Vehicule {

    int nombrePortes;

    // Constructeur
    Voiture(String marque, int vitesse, int nombrePortes) {

        super(marque, vitesse);

        this.nombrePortes = nombrePortes;
    }

    // Redefinition de la methode
    @Override
    void demarrer() {
        System.out.println("La voiture demarre avec une cle");
    }
}
class Moto extends Vehicule {

    String typeGuidon;

    // Constructeur
    Moto(String marque, int vitesse, String typeGuidon) {

        super(marque, vitesse);

        this.typeGuidon = typeGuidon;
    }

    // Redefinition de la methode
    @Override
    void demarrer() {
        System.out.println("La moto demarre avec un bouton");
    }
}
public class Location {

    public static void main(String[] args) {

        // 1. Creation des objets
        Voiture v1 = new Voiture("Toyota", 120, 4);

        Moto m1 = new Moto("Yamaha", 90, "Sportif");

        // 2. Afficher les informations
        System.out.println("--- VOITURE ---");
        v1.afficherInformations();
        System.out.println("Nombre de portes : " + v1.nombrePortes);

        System.out.println("\n--- MOTO ---");
        m1.afficherInformations();
        System.out.println("Type de guidon : " + m1.typeGuidon);

        // 3. Demarrer les vehicules
        v1.demarrer();
        m1.demarrer();

        // 4. Polymorphisme
        Vehicule v2 = new Voiture("BMW", 180, 4);

        v2.demarrer();
    }
}
