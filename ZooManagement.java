import java.util.Scanner;

public class ZooManagement {
    int nbrCages = 20;
    String zooName = "my zoo";

    public static void main(String[] args) {
        ZooManagement zoo = new ZooManagement();
        Scanner scanner = new Scanner(System.in);

        //  question 1
        System.out.println("question numero 1");
        System.out.println(zoo.zooName + " comporte " + zoo.nbrCages + " cages");
        System.out.println();

        //  question 2
        System.out.println("question numero 2 : Saisie utilisateur:");

        // zoo name
        System.out.print("donner le nom du zoo : ");
        zoo.zooName = scanner.nextLine().trim();
        while (zoo.zooName.isEmpty()) {
            System.out.print("Le nom du zoo ne peut pas être vide. donner le nom du zoo : ");
            zoo.zooName = scanner.nextLine().trim();
            if (zoo.zooName.isEmpty()) {
                System.out.println("Erreur: Le nom du zoo ne peut pas être vide!");
            }
        }

        //  numero cages
        System.out.print("donner le nombre de cages : ");
        while (!scanner.hasNextInt()) {
            System.out.println("Erreur: donner un nombre entier valide!");
            scanner.next();
        }
        zoo.nbrCages = scanner.nextInt();
        while (zoo.nbrCages <= 0) {
            System.out.print("Le nombre de cages doit être positif. donner un nombre valide : ");
            while (!scanner.hasNextInt()) {
                System.out.println("Erreur: donner un nombre entier valide!");
                scanner.next();
            }
            zoo.nbrCages = scanner.nextInt();
            if (zoo.nbrCages <= 0) {
                System.out.println("Erreur: Le nombre de cages doit être positif!");
            }
        }

        // Question 3" : afficher nouveau message
        System.out.println();
        System.out.println("Question numero 3");
        System.out.println(zoo.zooName + " comporte " + zoo.nbrCages + " cages :)");

        scanner.close();
    }
}