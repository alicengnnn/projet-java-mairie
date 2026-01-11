package equipe;

/** Classe de base commune aux personnes de la mairie. */
public class Personne {

    private final String nom;
    private final String prenom;
    private final int age;

    /**
     * Constructeur.
     *
     * @param nom 
     * @param prenom 
     * @param age 
     */
    public Personne(String nom, String prenom, int age) {
        if (nom == null || nom.isBlank()) throw new IllegalArgumentException("nom vide");
        if (prenom == null || prenom.isBlank()) throw new IllegalArgumentException("prenom vide");
        if (age < 0) throw new IllegalArgumentException("age negatif");
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
    }

    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public int getAge() { return age; }

    @Override
    /**
     * Méthode.
     *
     * @return 
     */
    public String toString() {
        return prenom + " " + nom + " (" + age + " ans)";
    }
}
