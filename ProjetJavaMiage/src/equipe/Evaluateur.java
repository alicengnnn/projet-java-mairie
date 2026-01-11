package equipe;

/**
 * Un évaluateur est spécialisé sur un seul type de coût : économique, social ou environnemental.
 */
public class Evaluateur extends Personne {

    private final TypeCout specialisation;

    /**
     * Constructeur.
     *
     * @param nom 
     * @param prenom 
     * @param age 
     * @param specialisation 
     */
    public Evaluateur(String nom, String prenom, int age, TypeCout specialisation) {
        super(nom, prenom, age);
        if (specialisation == null) throw new IllegalArgumentException("specialisation nulle");
        this.specialisation = specialisation;
    }

    /**
     * Retourne specialisation.
     *
     * @return 
     */
    public TypeCout getSpecialisation() {
        return specialisation;
    }

    /**
     * Méthode.
     *
     * @param p 
     * @param valeur 
     */
    public void evaluer(Projet p, double valeur) {
        if (p == null) throw new IllegalArgumentException("projet nul");
        if (valeur < 0) throw new IllegalArgumentException("cout negatif");
       /**
        * Constructeur.
        *
        * @param specialisation 
        */
        switch (specialisation) {
            case ECONOMIQUE -> p.setCoutEconomique(valeur);
            case SOCIAL -> p.setCoutSocial(valeur);
            case ENVIRONNEMENTAL -> p.setCoutEnvironnemental(valeur);
        }
    }

    @Override
    /**
     * Méthode.
     *
     * @return 
     */
    public String toString() {
        return "Evaluateur{" + super.toString() + ", specialisation=" + specialisation + "}";
    }
}
