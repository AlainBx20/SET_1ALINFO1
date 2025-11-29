import java.util.HashSet;
import java.util.TreeSet;
import java.util.Comparator;

public class EspritHashSet implements GestionEnseignant {
    private final HashSet<Enseignant> enseignants;

    public EspritHashSet() {
        this.enseignants = new HashSet<>();
    }

    @Override
    public void ajouterEnseignant(Enseignant e) {
        if (enseignants.add(e)) {
            System.out.println("Enseignant ajouté avec succès : " + e);
        } else {
            System.out.println("Enseignant déjà existant : " + e);
        }
    }

    @Override
    public boolean rechercherEnseignant(Enseignant e) {
        return enseignants.contains(e);
    }

    @Override
    public boolean rechercherEnseignant(int id) {
        for (Enseignant enseignant : enseignants) {
            if (enseignant.getId() == id) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void supprimerEnseignant(Enseignant e) {
        if (enseignants.remove(e)) {
            System.out.println("Enseignant supprimé avec succès : " + e);
        } else {
            System.out.println("Enseignant non trouvé : " + e);
        }
    }

    @Override
    public void displayEnseignants() {
        if (enseignants.isEmpty()) {
            System.out.println("Aucun enseignant dans la liste.");
        } else {
            System.out.println("Liste des enseignants (HashSet) :");
            for (Enseignant enseignant : enseignants) {
                System.out.println(enseignant);
            }
        }
    }

    public TreeSet<Enseignant> triParID() {
        TreeSet<Enseignant> sorted = new TreeSet<>(Comparator.comparingInt(Enseignant::getId));
        sorted.addAll(enseignants);
        return sorted;
    }

    public TreeSet<Enseignant> triParNom() {
        TreeSet<Enseignant> sorted = new TreeSet<>(Comparator.comparing(Enseignant::getNom)
                .thenComparing(Enseignant::getPrenom)
                .thenComparingInt(Enseignant::getId));
        sorted.addAll(enseignants);
        return sorted;
    }
}
