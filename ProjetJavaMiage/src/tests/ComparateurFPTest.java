package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import sacADos.objet;
import solveur.glouton.comparateurFP;

public class ComparateurFPTest {

    @Test
    /**
     * Méthode.
     */
    public void testComparateurFPOrdreInverse() {
        // fP(o1) = 10 / (1+1) = 5
        objet o1 = new objet(10, new int[]{1, 1});

        // fP(o2) = 9 / (1+2) = 3
        objet o2 = new objet(9, new int[]{1, 2});

        comparateurFP comp = new comparateurFP();

        assertTrue(comp.compare(o1, o2) > 0 || comp.compare(o1, o2) == 0);
    }
}
