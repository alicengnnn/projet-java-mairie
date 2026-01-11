package equipe;

/**
 * Un projet proposé pour la municipalité.
 * Un projet est complet quand ses 3 coûts (éco, social, env) et son bénéfice sont renseignés.
 */
public class Projet {

    private final String titre;
    private final String description;
    private final Secteur secteur;

    private double coutEconomique = -1;
    private double coutSocial = -1;
    private double coutEnvironnemental = -1;

    private double benefice = -1;

    /**
     * Constructeur.
     *
     * @param titre 
     * @param description 
     * @param secteur 
     */
    public Projet(String titre, String description, Secteur secteur) {
        if (titre == null || titre.isBlank()) throw new IllegalArgumentException("titre vide");
        if (description == null) throw new IllegalArgumentException("description nulle");
        if (secteur == null) throw new IllegalArgumentException("secteur nul");
        this.titre = titre;
        this.description = description;
        this.secteur = secteur;
    }

    // --- getters ---
    public String getTitre() { return titre; }
    public String getDescription() { return description; }
    public Secteur getSecteur() { return secteur; }
    public double getCoutEconomique() { return coutEconomique; }
    public double getCoutSocial() { return coutSocial; }
    public double getCoutEnvironnemental() { return coutEnvironnemental; }
    public double getBenefice() { return benefice; }

    // --- setters (évaluation) ---
    public void setCoutEconomique(double v) { this.coutEconomique = v; }
    public void setCoutSocial(double v) { this.coutSocial = v; }
    public void setCoutEnvironnemental(double v) { this.coutEnvironnemental = v; }
    public void setBenefice(double b) { this.benefice = b; }

    /**
     * Méthode.
     *
     * @return 
     */
    public boolean estComplet() {
        return coutEconomique >= 0 && coutSocial >= 0 && coutEnvironnemental >= 0 && benefice >= 0;
    }

    @Override
    /**
     * Méthode.
     *
     * @return 
     */
    public String toString() {
        return "Projet{" +
                "titre='" + titre + '\'' +
                ", secteur=" + secteur +
                ", coutEco=" + coutEconomique +
                ", coutSocial=" + coutSocial +
                ", coutEnv=" + coutEnvironnemental +
                ", benefice=" + benefice +
                ", complet=" + estComplet() +
                '}';
    }
}
