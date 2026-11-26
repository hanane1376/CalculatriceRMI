
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Serveur {

    public static void main(String[] args) {

        try {

            // 1. Instanciation de l'objet distant
            CalculatriceIntf calc = new CalculatriceImpl();

            // 2. Création du registre RMI sur le port 1099
            LocateRegistry.createRegistry(1099);

            // 3. Dépôt de la référence de l'objet distant
            Naming.rebind("rmi://localhost:1099/Calcul", calc);

            System.out.println("Serveur prêt !");
            System.out.println("Objet distant enregistré avec succès.");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }
}
