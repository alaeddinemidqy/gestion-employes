package DOSSIER;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
public class Test11 {
    public static void main(String[] args) {
        // Date et heureactuelles
        Date d1 = new Date();
        System.out.println("Date actuelle : " + d1);

        // Nombre de millisecondes depuis 1970
        long ms =d1.getTime();
        System.out.println("Millisecondes depuis 1970 : " + ms);

        // Créer une date à partir des millisecondes
        Date d2 = new Date(ms);
        System.out.println("Dte reconstruite : "+ d2);

        // Comparer deux dates Date d3 = new Date(ms + 60000); // Ajouter 1 minute
        Date d3 = new Date(ms + 60000); // Ajouter un minute
         System.out.println("Date after" +d3.after(d2));
          Date date = new Date();

        DateFormat df = new SimpleDateFormat("dd/MM/yyyy");

        String resultat = df.format(date);

        System.out.println(resultat);
        
}
}
