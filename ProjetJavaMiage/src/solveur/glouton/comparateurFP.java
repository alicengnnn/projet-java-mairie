package solveur.glouton;

import java.util.Comparator;
import sacADos.objet;

/** fP(o) = utilite / somme(couts). */
public class comparateurFP implements Comparator<objet> {
    @Override
    /**
     * Méthode.
     *
     * @param o1 
     * @param o2 
     * @return 
     */
    public int compare(objet o1, objet o2) {
        return Double.compare(score(o1), score(o2));
    }

    /**
     * Méthode.
     *
     * @param o 
     * @return 
     */
    private double score(objet o) {
        long somme = 0;
        for (int c : o.getCouts()) somme += c;
        if (somme <= 0) return Double.POSITIVE_INFINITY;
        return (double) o.getUtilite() / (double) somme;
    }
}
