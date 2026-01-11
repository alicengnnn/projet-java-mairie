package solveur;

import sacADos.objet;
import sacADos.sacADos;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Implémentation de Hill Climbing pour le sac à dos multidimensionnel.

public class hillClimbingSolver {


    /**
     * Résout le problème et retourne une solution.
     *
     * @param sac 
     * @param solutionInitiale 
     * @return 
     */
    public List<objet> solve(sacADos sac, List<objet> solutionInitiale) {

        if (sac == null) {
            throw new IllegalArgumentException("L'instance de sac à dos ne peut pas être nulle.");
        }
        if (solutionInitiale == null) {
            throw new IllegalArgumentException("La solution initiale ne peut pas être nulle.");
        }

        List<objet> solutionCourante = new ArrayList<>(solutionInitiale);

        while (true) {
            int utiliteCourante = calculerUtiliteTotale(solutionCourante);

            // Générer tous les voisins admissibles (t = 1)
            List<List<objet>> voisins = genererVoisinsAdmissibles(sac, solutionCourante);

            if (voisins.isEmpty()) {
                // Aucun voisin admissible -> optimum local
                return solutionCourante;
            }

            // Chercher le meilleur voisin
            List<objet> meilleurVoisin = solutionCourante;
            int meilleureUtilite = utiliteCourante;

            for (List<objet> v : voisins) {
                int u = calculerUtiliteTotale(v);
              
                if (u > meilleureUtilite) {
                    meilleureUtilite = u;
                    meilleurVoisin = v;
                }
            }

            // Si aucun voisin n'améliore, on s'arrête
          
            if (meilleureUtilite <= utiliteCourante || meilleurVoisin == solutionCourante) {
                return solutionCourante;
            }

            // Sinon on a une nv solution 
            solutionCourante = meilleurVoisin;
        }
    }

    // ---- Fonctions utilitaires ----

    /**
     * Méthode.
     *
     * @param sac 
     * @param solutionCourante 
     * @return 
     */
    private List<List<objet>> genererVoisinsAdmissibles(sacADos sac, List<objet> solutionCourante) {
        List<List<objet>> voisins = new ArrayList<>();

        int dimension = sac.getDimension();
        int[] budgets = sac.getBudgets();
        List<objet> tousLesObjets = sac.getObjets();

        Set<objet> dansSolution = new HashSet<>(solutionCourante);

        // Voisins par retrait : enlever un objet
       
        for (objet o : solutionCourante) {
            List<objet> voisin = new ArrayList<>(solutionCourante);
            voisin.remove(o);
            if (estAdmissible(voisin, budgets, dimension)) {
                voisins.add(voisin);
            }
        }

        // Voisins par ajout  : ajouter un objet qui n'est pas dedans
        
       
        for (objet o : tousLesObjets) {
            if (!dansSolution.contains(o)) {
                List<objet> voisin = new ArrayList<>(solutionCourante);
                voisin.add(o);
                if (estAdmissible(voisin, budgets, dimension)) {
                    voisins.add(voisin);
                }
            }
        }

        return voisins;
    }

    /**
     * Méthode.
     *
     * @param solution 
     * @param budgets 
     * @param dimension 
     * @return 
     */
    private boolean estAdmissible(List<objet> solution, int[] budgets, int dimension) {
        int[] coutsTotaux = calculerCoutsTotaux(solution, dimension);
       
        for (int dim = 0; dim < dimension; dim++) {
          
            if (coutsTotaux[dim] > budgets[dim]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Méthode.
     *
     * @param solution 
     * @return 
     */
    private int calculerUtiliteTotale(List<objet> solution) {
        int somme = 0;
       
        for (objet o : solution) {
            somme += o.getUtilite();
        }
        return somme;
    }

    /**
     * Méthode.
     *
     * @param solution 
     * @param dimension 
     * @return 
     */
    private int[] calculerCoutsTotaux(List<objet> solution, int dimension) {
        int[] res = new int[dimension];
      
        for (objet o : solution) {
            int[] couts = o.getCouts();
            for (int dim = 0; dim < dimension; dim++) {
                res[dim] += couts[dim];
            }
        }
        return res;
    }
}
