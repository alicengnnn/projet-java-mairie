package solveur.glouton;

import sacADos.objet;
import sacADos.sacADos;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class gloutonRetraitSolver {

    /**
     * Méthode gloutonne "à retrait" :
     * @param sac         instance du sac à dos (objets, budgets, dimension)
     * @param compRetrait critère d'ordre pour la phase de retrait
     * @param compAjout   critère d'ordre pour la phase d'ajout
     * @return la liste d'objets sélectionnés dans la solution finale
     */
    public List<objet> solve(sacADos sac,
                             Comparator<objet> compRetrait,
                             Comparator<objet> compAjout) {

        int k = sac.getDimension();
        int[] budgets = sac.getBudgets();

        // ----- 1. S = O (on prend tous les objets) -----
        List<objet> tousLesObjets = new ArrayList<>(sac.getObjets());
        List<objet> solution = new ArrayList<>(tousLesObjets);

        // ----- 2. Ordre de retrait : du moins intéressant au plus intéressant -----
        List<objet> ordreRetrait = new ArrayList<>(tousLesObjets);
        // on suppose que le comparator renvoie "plus petit = moins intéressant"
        ordreRetrait.sort(compRetrait); // donc index 0 = moins intéressant

        // ----- 3. Phase de retrait -----
        int i = 0;
        while (!respecteBudgets(solution, budgets, k) && i < ordreRetrait.size()) {
            objet o = ordreRetrait.get(i);
            // on enlève l'objet courant de S s'il est encore dedans
            solution.remove(o);
            i++;
        }

        // à ce stade :
        // - soit solution respecte les budgets
        // - soit on a retiré tout ce qu'on pouvait (cas pathologique)

        // Si ça ne respecte toujours pas les budgets, on renvoie ce qu'on a (ou une liste vide)
        if (!respecteBudgets(solution, budgets, k)) {
            // ici tu peux choisir : renvoyer solution ou une liste vide
            return solution;
        }

        // ----- 4. Phase d'ajout glouton à partir de la solution actuelle -----

        // 4.1 Calcul des budgets restants
        int[] coutsActuels = coutsTotaux(solution, k);
        int[] budgetsRestants = new int[k];
       /**
        * Constructeur.
        *
        * @param dim++ 
        */
        for (int dim = 0; dim < k; dim++) {
            budgetsRestants[dim] = budgets[dim] - coutsActuels[dim];
        }

        // 4.2 Candidats = objets qui NE SONT PAS déjà dans la solution
        Set<objet> dejaPris = new HashSet<>(solution);
        List<objet> candidats = new ArrayList<>();
        for (objet o : tousLesObjets) {
            if (!dejaPris.contains(o)) {
                candidats.add(o);
            }
        }

        // 4.3 On trie les candidats du plus intéressant au moins intéressant (phase ajout)
        // on suppose que compAjout définit "plus petit = moins intéressant"
        candidats.sort(compAjout.reversed()); // donc on parcourt du plus intéressant au moins

        // 4.4 On ajoute gloutonnement

        for (objet o : candidats) {
            int[] coutsO = o.getCouts();
            boolean possible = true;

            for (int dim = 0; dim < k; dim++) {

                if (coutsO[dim] > budgetsRestants[dim]) {
                    possible = false;
                    break;
                }
            }

            if (possible) {
                solution.add(o);

                for (int dim = 0; dim < k; dim++) {
                    budgetsRestants[dim] -= coutsO[dim];
                }
            }
        }

        // ----- 5. Solution finale -----
        return solution;
    }

    /**
     * Méthode.
     *
     * @param selection 
     * @param budgets 
     * @param dimension 
     * @return 
     */
    private boolean respecteBudgets(List<objet> selection, int[] budgets, int dimension) {
        int[] couts = coutsTotaux(selection, dimension);

        for (int dim = 0; dim < dimension; dim++) {

            if (couts[dim] > budgets[dim]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Méthode.
     *
     * @param selection 
     * @param dimension 
     * @return 
     */
    private int[] coutsTotaux(List<objet> selection, int dimension) {
        int[] res = new int[dimension];

        for (objet o : selection) {
            int[] coutsO = o.getCouts();
            for (int dim = 0; dim < dimension; dim++) {
                res[dim] += coutsO[dim];
            }
        }
        return res;
    }
}
