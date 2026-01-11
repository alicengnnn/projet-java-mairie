package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import sacADos.objet;
import sacADos.sacADos;
import solveur.glouton.comparateurFP;
import solveur.glouton.gloutonAjoutSolver;

public class GloutonAjoutSolverTest {

    /**
     * Méthode.
     *
     * @param budgets 
     * @return 
     */
    private sacADos buildInstance(int[] budgets) {
        sacADos sac = new sacADos(budgets);
        sac.ajouterObjet(new objet(6, new int[]{4}));
        sac.ajouterObjet(new objet(4, new int[]{2}));
        sac.ajouterObjet(new objet(3, new int[]{1}));
        return sac;
    }

    @Test
    /**
     * Méthode.
     */
    public void testGloutonRetourneSolutionAdmissible() {
        int[] budgetsInit = new int[]{5};
        sacADos instance = buildInstance(budgetsInit.clone());

        gloutonAjoutSolver solver = new gloutonAjoutSolver();
        List<objet> selection = solver.solve(instance, new comparateurFP());

        assertNotNull(selection);

        // Vérification avec les budgets d’origine (important)
        sacADos verif = new sacADos(budgetsInit.clone());
        assertTrue(verif.respecteContraintes(selection));
    }
}
