package DOSSIER;
import java.util.ArrayList;
import java.util.Scanner;
 class Personne {

    // 1. Attributs privés
    private String nom;
    private String prenom;
    private int age;

    // 2. Constructeur
    public Personne(String nom, String prenom, int age) {
        this.nom = nom;
        this.prenom = prenom;
    }

    // 3. Getters et setters
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Age invalide !");
        }
    }

    // 4. toString()
    public String toString() {
        return nom + " " + prenom + " (" + age + " ans)";
    }

    // 5. sePresenter()
    public String sePresenter() {
        return "Je suis une personne";
    }
}

 class Etudiant extends Personne {

    // 1. Attribut
    private double note;

    // 2. Constructeur
    public Etudiant(String nom, String prenom, int age, double note) {
        super(nom, prenom, age);
        this.note = note;
    }

    // 3. Getter et Setter
    public double getNote() {
        return note;
    }

    public void setNote(double note) {
        this.note = note;
    }

    // 4. Méthode mention()
    public String mention() {

        if (note >= 16) {
            return "Très bien";
        }
        else if (note >= 14) {
            return "Bien";
        }
        else if (note >= 12) {
            return "Assez bien";
        }
        else if (note >= 10) {
            return "Passable";
        }
        else {
            return "Ajourné";
        }
    }

    // 5. Redéfinition de toString()
    @Override
    public String toString() {
        return super.toString() + " | Note : " + note
                + " | Mention : " + mention();
    }

    // 6. Redéfinition de sePresenter()
    @Override
    public String sePresenter() {
        return "Je suis un étudiant";
    }
}

 class Enseignant extends Personne {

    // 1. Attributs
    private String matiere;
    private double salaire;

    // 2. Constructeur
    public Enseignant(String nom, String prenom, int age,
                      String matiere, double salaire) {

        super(nom, prenom, age);

        this.matiere = matiere;
        this.salaire = salaire;
    }

    // 3. Getters et Setters
    public String getMatiere() {
        return matiere;
    }

    public void setMatiere(String matiere) {
        this.matiere = matiere;
    }

    public double getSalaire() {
        return salaire;
    }

    public void setSalaire(double salaire) {
        this.salaire = salaire;
    }

    // 4. Redéfinition de toString()
    @Override
    public String toString() {
        return super.toString() + " | Matière : " + matiere
               + " | Salaire : " + salaire;
    }

    // 5. Redéfinition de sePresenter()
    @Override
    public String sePresenter() {
        return "Je suis un enseignant de " + matiere;
    }
}
    class gestion_ecole{
        public static void main(String[] args){
            ArrayList<Etudiant> etudiants = new ArrayList<>();
            etudiants.add(new Etudiant("Alaoui", "Ahmed", 20, 16));
            etudiants.add(new Etudiant("Amrani", "Youssef", 21, 12));
            etudiants.add(new Etudiant("Karimi", "Sara", 19, 18));
            etudiants.add(new Etudiant("Bennani", "Omar", 22, 9));
            etudiants.add(new Etudiant("Fassi", "Salma", 20, 14));

            for (int i = 0; i < etudiants.size();i++){
                System.out.println(etudiants.get(i));
            }
            double Somme = 0;
            for( Etudiant e:etudiants){
                Somme=Somme+e.getNote();
            }
            double moyenne = Somme / etudiants.size();
            System.out.println("Moyenne : " + moyenne);

            String recherche = "Alaoui";
            int i =0;
            boolean  trouver = false;
            while(i< etudiants.size()){
                if(etudiants.get(i).getNom().equals(recherche)){
                    trouver = true;
                    break;
                }
                i++;
            }
            if (trouver) {
                System.out.println("Trouvé");
            }else{
                System.out.println("Introuvable");
            }
            Etudiant Meilleur = etudiants.get(0);
            for(Etudiant e : etudiants){
                if (e.getNote()>Meilleur.getNote()) {
                    Meilleur = e;
                }
            }
            System.out.println("la meiller note est : "+ Meilleur);
            
            int nombreAdmis =0;
            for(Etudiant e : etudiants){
                if(e.getNote()>=10){
                    nombreAdmis++;
                }
            }
             ArrayList<Personne> personnes = new ArrayList<>();

            // 2. Ajouter des étudiants
            personnes.add(new Etudiant("Alaoui", "Youssef", 20, 15.5));
            personnes.add(new Etudiant("Bennani", "Sara", 19, 17.0));

            // 3. Ajouter des enseignants
            personnes.add(new Enseignant("Idrissi", "Karim", 40, "Mathématiques", 8000));
            personnes.add(new Enseignant("Tazi", "Nadia", 35,"Informatique", 9000));

            // 4. Parcourir la liste
            for (Personne p : personnes) {

                // Appeler et afficher la bonne méthode
                System.out.println(p.sePresenter());
        }
        Scanner sc = new Scanner(System.in);
        int choix;
        do {
            // Affichage du menu
            System.out.println("\n===== MENU =====");
            System.out.println("1. Afficher");
            System.out.println("2. Moyenne");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();

            // Traitement du choix
            switch (choix) {
                case 1:
                    System.out.println("→ Affichage des étudiants...");
                    for (Etudiant e : etudiants) {
                    System.out.println(e);
                    }
                    break;

                case 2:
                    System.out.println("→ Calcul de la moyenne...");
                   double somme = 0;

                for (Etudiant e : etudiants) {
                    somme += e.getNote();
                }

                double Moyenne = somme / etudiants.size();

                System.out.println("Moyenne : " + Moyenne);

                break;
                case 0:
                System.out.println("Au revoir !");
                break;
                 default:
                     System.out.println("Choix invalide !");
            }
        } while (choix != 0);  
        sc.close();
    }
    }
