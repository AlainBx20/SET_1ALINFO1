import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        System.out.println("========== Test avec EspritHashSet ==========\n");

        EspritHashSet gestionHashSet = new EspritHashSet();

        Enseignant e1 = new Enseignant(1, "Dupont", "Jean");
        Enseignant e2 = new Enseignant(2, "Martin", "Marie");
        Enseignant e3 = new Enseignant(3, "Bernard", "Pierre");
        Enseignant e4 = new Enseignant(1, "Durand", "Sophie");

        System.out.println("--- Test ajouterEnseignant ---");
        gestionHashSet.ajouterEnseignant(e1);
        gestionHashSet.ajouterEnseignant(e2);
        gestionHashSet.ajouterEnseignant(e3);
        gestionHashSet.ajouterEnseignant(e4);

        System.out.println("\n--- Test displayEnseignants ---");
        gestionHashSet.displayEnseignants();

        System.out.println("\n--- Test rechercherEnseignant (par objet) ---");
        System.out.println("Recherche de e2 : " + gestionHashSet.rechercherEnseignant(e2));
        System.out.println("Recherche de e4 : " + gestionHashSet.rechercherEnseignant(e4));

        System.out.println("\n--- Test rechercherEnseignant (par id) ---");
        System.out.println("Recherche de l'id 2 : " + gestionHashSet.rechercherEnseignant(2));
        System.out.println("Recherche de l'id 5 : " + gestionHashSet.rechercherEnseignant(5));

        System.out.println("\n--- Test supprimerEnseignant ---");
        gestionHashSet.supprimerEnseignant(e2);
        gestionHashSet.displayEnseignants();

        System.out.println("\n--- Test des getters et setters ---");
        Enseignant e5 = new Enseignant();
        e5.setId(5);
        e5.setNom("Leroy");
        e5.setPrenom("Alice");
        System.out.println("Nouvel enseignant créé avec setters : " + e5);
        System.out.println("Id: " + e5.getId() + ", Nom: " + e5.getNom() + ", Prénom: " + e5.getPrenom());

        System.out.println("\n--- Test de la méthode equals ---");
        Enseignant e6 = new Enseignant(1, "Autre", "Nom");
        System.out.println("e1.equals(e6) (même id) : " + e1.equals(e6));
        System.out.println("e1.equals(e3) (id différent) : " + e1.equals(e3));

        System.out.println("\n--- Test de la méthode toString ---");
        System.out.println("e1 : " + e1);

        System.out.println("\n--- Test triParID ---");
        gestionHashSet.ajouterEnseignant(e5);
        TreeSet<Enseignant> triID = gestionHashSet.triParID();
        System.out.println("Liste triée par ID :");
        for (Enseignant e : triID) {
            System.out.println(e);
        }

        System.out.println("\n--- Test triParNom ---");
        TreeSet<Enseignant> triNom = gestionHashSet.triParNom();
        System.out.println("Liste triée par Nom :");
        for (Enseignant e : triNom) {
            System.out.println(e);
        }

        System.out.println("\n\n========== Test avec EspritTreeSet ==========\n");

        GestionEnseignant gestionTreeSet = new EspritTreeSet();

        System.out.println("--- Test ajouterEnseignant (ajout dans le désordre) ---");
        gestionTreeSet.ajouterEnseignant(new Enseignant(5, "Petit", "Luc"));
        gestionTreeSet.ajouterEnseignant(new Enseignant(2, "Moreau", "Anne"));
        gestionTreeSet.ajouterEnseignant(new Enseignant(8, "Simon", "Paul"));
        gestionTreeSet.ajouterEnseignant(new Enseignant(1, "Roux", "Emma"));
        gestionTreeSet.ajouterEnseignant(new Enseignant(3, "Blanc", "Louis"));

        System.out.println("\n--- Test displayEnseignants (TreeSet trié par id) ---");
        gestionTreeSet.displayEnseignants();

        System.out.println("\n--- Test rechercherEnseignant (par id) ---");
        System.out.println("Recherche de l'id 5 : " + gestionTreeSet.rechercherEnseignant(5));
        System.out.println("Recherche de l'id 10 : " + gestionTreeSet.rechercherEnseignant(10));

        System.out.println("\n--- Test supprimerEnseignant ---");
        Enseignant aSupprimer = new Enseignant(2, "Moreau", "Anne");
        gestionTreeSet.supprimerEnseignant(aSupprimer);
        gestionTreeSet.displayEnseignants();

        System.out.println("\n========== Fin des tests ==========");
    }
}