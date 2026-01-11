package solveur.glouton;

import java.util.Comparator;
import sacADos.objet;

// fmax(o) = utilite / max(couts).
public class comparateurFMax implements Comparator<objet> {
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
     * @param o : objet 
     * @return 
     */
    private double score(objet o) {
        int max = 0;
        for (int c : o.getCouts()) max = Math.max(max, c);
        if (max <= 0) return Double.POSITIVE_INFINITY;
        return (double) o.getUtilite() / (double) max;
    }
}
