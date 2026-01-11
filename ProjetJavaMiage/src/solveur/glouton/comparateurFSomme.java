package solveur.glouton;

import java.util.Comparator;
import sacADos.objet;

public class comparateurFSomme implements Comparator<objet> {

    @Override
    /**
     * Méthode.
     *
     * @param o1 
     * @param o2 
     * @return 
     */
    public int compare(objet o1, objet o2) {
        double f1 = calculFSomme(o1);
        double f2 = calculFSomme(o2);

        return Double.compare(f1, f2); // plus petit vers plus grand -> sera inversé dans le solver
    }

    /**
     * Méthode.
     *
     * @param o 
     * @return 
     */
    private double calculFSomme(objet o) {
        int somme = 0;
        for (int c : o.getCouts()) somme += c;
        return (double) o.getUtilite() / somme;
    }
}
