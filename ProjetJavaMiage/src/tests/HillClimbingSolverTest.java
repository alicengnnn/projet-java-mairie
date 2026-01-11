package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import sacADos.objet;
import sacADos.sacADos;
import solveur.hillClimbingSolver;
import solveur.glouton.comparateurFP;
import solveur.glouton.gloutonAjoutSolver;

public class HillClimbingSolverTest {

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
    public void testHillClimbingAmelioreOuEgaleEtResteAdmissible() {
        int[] budgetsInit = new int[]{5};

        sacADos instancePourGlouton = buildInstance(budgetsInit.clone());
        gloutonAjoutSolver glouton = new gloutonAjoutSolver();
        List<objet> initiale = glouton.solve(instancePourGlouton, new comparateurFP());

        sacADos instancePourHC = buildInstance(budgetsInit.clone());
        hillClimbingSolver hc = new hillClimbingSolver();
        List<objet> amelioree = hc.solve(instancePourHC, initiale);

        assertNotNull(amelioree);

        sacADos verif = new sacADos(budgetsInit.clone());
        assertTrue(verif.respecteContraintes(amelioree));

        // Hill Climbing ne doit pas faire pire que la solution initiale
        assertTrue(instancePourHC.utiliteTotale(amelioree) >= instancePourHC.utiliteTotale(initiale));
    }
}
