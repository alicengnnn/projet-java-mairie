package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import sacADos.objet;

public class ObjetTest {

    @Test
    /**
     * Méthode.
     */
    public void testGetUtilite() {
        int[] couts = {2, 3, 4};
        objet o = new objet(10, couts);
        assertEquals(10, o.getUtilite());
    }

    @Test
    /**
     * Méthode.
     */
    public void testGetCouts() {
        int[] couts = {1, 2, 3};
        objet o = new objet(5, couts);
        assertArrayEquals(couts, o.getCouts());
    }
}
