package equipe;

/** L'élu évalue le bénéfice d'un projet. */
public class Elu extends Personne {

    /**
     * Constructeur.
     *
     * @param nom 
     * @param prenom 
     * @param age 
     */
    public Elu(String nom, String prenom, int age) {
        super(nom, prenom, age);
    }

    /**
     * Méthode.
     *
     * @param p 
     * @param benefice 
     */
    public void attribuerBenefice(Projet p, double benefice) {
        if (p == null) throw new IllegalArgumentException("projet nul");
        if (benefice < 0) throw new IllegalArgumentException("benefice negatif");
        p.setBenefice(benefice);
    }

    @Override
    /**
     * Méthode.
     *
     * @return 
     */
    public String toString() {
        return "Elu{" + super.toString() + "}";
    }
}
