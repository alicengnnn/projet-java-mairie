package sacADos;

import java.util.ArrayList;
import java.util.List;

public class sacADos {

    private int dimension;
    private int[] budgets;
    private List<objet> objets;

    /**
     * Constructeur.
     *
     * @param budgets 
     */
    public sacADos(int[] budgets) {
        this.dimension = budgets.length;
        this.budgets = budgets;
        this.objets = new ArrayList<>();
    }
    
    // getters

    /**
     * Retourne dimension.
     *
     * @return 
     */
    public int getDimension() {
        return dimension;
    }

    /**
     * Retourne budgets.
     *
     * @return 
     */
    public int[] getBudgets() {
        return java.util.Arrays.copyOf(budgets, budgets.length);
    }

    /**
     * Retourne objets.
     *
     * @return 
     */
    public List<objet> getObjets() {
        return new ArrayList<>(objets);
    }

    /**
     * Ajoute un élément.
     *
     * @param o 
     */
    public void ajouterObjet(objet o) {
        if (o.getCouts().length != dimension) // d'où l'utilisation du public pour getCouts de la classe Objet
            throw new IllegalArgumentException("L'objet ne correspond pas à la dimension du problème.");

        objets.add(o); // si l'objet est de bonne dimension, on peut l'inserer dans le sac
    }

    // methode pour verifier si un ensemble d’objets respecte les contraintes de budgets
    /**
     * Méthode.
     *
     * @param selection 
     * @return 
     */
    public boolean respecteContraintes(List<objet> selection) {
        int[] sommeCouts = new int[dimension];

       /**
        * Constructeur.
        *
        * @param selection 
        */
        for (objet obj : selection) {
            int[] couts = obj.getCouts();
           /**
            * Constructeur.
            *
            * @param i++ 
            */
            for (int i = 0; i < dimension; i++) {
                sommeCouts[i] += couts[i];
                if (sommeCouts[i] > budgets[i])
                    return false;
            }
        }
        return true;
    }

    // pour calculer l’utilité totale d’un ensemble d’objets
    /**
     * Méthode.
     *
     * @param selection 
     * @return 
     */
    public int utiliteTotale(List<objet> selection) {
        int total = 0;
       /**
        * Constructeur.
        *
        * @param selection 
        */
        for (objet obj : selection) {
            total += obj.getUtilite();
        }
        return total;
    }

    @Override
    /**
     * Méthode.
     *
     * @return 
     */
    public String toString() {
        return "SacADos(dimension=" + dimension +
               ", budgets=" + java.util.Arrays.toString(budgets) +
               ", objets=" + objets + ")";
    }
}
