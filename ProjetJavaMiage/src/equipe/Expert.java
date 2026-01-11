package equipe;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/**
 * Un expert peut proposer des projets dans ses secteurs de compétence.
 */
public class Expert extends Personne {

    private final List<Secteur> competences;

    /**
     * Constructeur.
     *
     * @param nom 
     * @param prenom 
     * @param age 
     * @param competences 
     */
    public Expert(String nom, String prenom, int age, List<Secteur> competences) {
        super(nom, prenom, age);
        if (competences == null || competences.isEmpty()) {
            throw new IllegalArgumentException("competences vides");
        }
        this.competences = new ArrayList<>(competences);
    }

    /**
     * Retourne competences.
     *
     * @return 
     */
    public List<Secteur> getCompetences() {
        return new ArrayList<>(competences);
    }

    /**
     * Méthode.
     *
     * @param titre 
     * @param description 
     * @param secteur 
     * @return 
     */
    public Projet proposerProjet(String titre, String description, Secteur secteur) {
        Objects.requireNonNull(secteur);
        if (!competences.contains(secteur)) {
            throw new IllegalArgumentException("Cet expert n'a pas la competence pour ce secteur : " + secteur);
        }
        return new Projet(titre, description, secteur);
    }

    /**
     * Méthode.
     *
     * @param rng 
     * @return 
     */
    public Projet proposerProjetAleatoire(Random rng) {
        Objects.requireNonNull(rng);
        Secteur s = competences.get(rng.nextInt(competences.size()));
        String titre = "Projet " + s + " #" + (1000 + rng.nextInt(9000));
        String description = "Amelioration du secteur " + s + " pour Dauphine City.";
        return new Projet(titre, description, s);
    }

    @Override
    /**
     * Méthode.
     *
     * @return 
     */
    public String toString() {
        return "Expert{" + super.toString() + ", competences=" + competences + "}";
    }
}
