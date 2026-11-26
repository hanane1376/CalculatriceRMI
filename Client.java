
import java.rmi.Naming;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {

        try {

            // Recuperation de la reference distante
            CalculatriceIntf stub =
                (CalculatriceIntf) Naming.lookup(
                    "rmi://localhost:1099/Calcul"
                );

            Scanner sc = new Scanner(System.in);

            char choix;

            do {

                // Affichage du menu principal
                System.out.println("\n===== CALCULATRICE RMI =====");
                System.out.println("+ : Addition");
                System.out.println("- : Soustraction");
                System.out.println("* : Multiplication");
                System.out.println("/ : Division");
                System.out.println("q : Quitter");

                System.out.print("\nChoisissez une operation : ");
                choix = sc.next().charAt(0);

                // Verification du choix
                if (choix == 'q' || choix == 'Q') {
                    System.out.println("Fermeture de la calculatrice...");
                    break;
                }

                if (choix != '+' && choix != '-' &&
                    choix != '*' && choix != '/') {

                    System.out.println("Operation invalide !");
                    continue;
                }

                // Saisie des deux nombres
                System.out.print("Entrez le nombre A : ");
                int a = sc.nextInt();

                System.out.print("Entrez le nombre B : ");
                int b = sc.nextInt();

                // Appel de la methode distante
                switch (choix) {

                    case '+':
                        System.out.println("Resultat : " + stub.Add(a, b));
                        break;

                    case '-':
                        System.out.println("Resultat : " + stub.Sub(a, b));
                        break;

                    case '*':
                        System.out.println("Resultat : " + stub.Mul(a, b));
                        break;

                    case '/':
                        System.out.println("Resultat : " + stub.Div(a, b));
                        break;

                }

            } while (true);

            sc.close();

            System.out.println("Client deconnecte.");

        } catch (Exception e) {

            System.out.println("Erreur : " + e.getMessage());

        }

    }
}
