import java.util.TreeSet;
import java.util.Comparator;

public class EspritTreeSet implements GestionEnseignant {
    private final TreeSet<Enseignant> enseignants;

    public EspritTreeSet() {
        this.enseignants = new TreeSet<>(Comparator.comparingInt(Enseignant::getId));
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
            System.out.println("Liste des enseignants (TreeSet - triés par id) :");
            for (Enseignant enseignant : enseignants) {
                System.out.println(enseignant);
            }
        }
    }
}
