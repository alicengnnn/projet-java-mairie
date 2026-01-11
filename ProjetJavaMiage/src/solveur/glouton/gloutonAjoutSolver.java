package solveur.glouton;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import sacADos.*;

public class gloutonAjoutSolver {

    /**
     * Résout le problème et retourne une solution.
     *
     * @param sac 
     * @param comparator 
     * @return solution
     */
    public List<objet> solve(sacADos sac, Comparator<objet> comparator) {

        // Copie des objets pour ne pas modifier la liste d'origine
        List<objet> copieSac = new ArrayList<>(sac.getObjets());

        // Tri du plus intéressant au moins intéressant
        copieSac.sort(comparator.reversed());

        int k = sac.getDimension();
        int[] budgetsRestants = sac.getBudgets(); // copie defensive via getBudgets()
        List<objet> solution = new ArrayList<>();


        for (objet o : copieSac) {

            boolean ajoutePossible = true;
            int[] couts = o.getCouts();

            // on effectue verifications des contraintes

            for (int dim = 0; dim < k; dim++) {

                if (couts[dim] > budgetsRestants[dim]) {
                    ajoutePossible = false;
                    break;
                }
            }

            if (ajoutePossible) {            // on ajoute si c'est possible
                solution.add(o);
                for (int dim = 0; dim < k; dim++) {
                    budgetsRestants[dim] -= couts[dim];
                }
            }
        }

        return solution;
    }
} 
