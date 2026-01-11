package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import sacADos.objet;
import sacADos.sacADos;

public class SacADosTest {

    @Test
    /**
     * Méthode.
     */
    public void testRespecteContraintesTrue() {
        sacADos sac = new sacADos(new int[]{5, 5});

        List<objet> selection = new ArrayList<>();
        selection.add(new objet(4, new int[]{2, 2}));
        selection.add(new objet(3, new int[]{2, 1})); // total = [4,3] <= [5,5]

        assertTrue(sac.respecteContraintes(selection));
    }

    @Test
    /**
     * Méthode.
     */
    public void testRespecteContraintesFalse() {
        sacADos sac = new sacADos(new int[]{5, 5});

        List<objet> selection = new ArrayList<>();
        selection.add(new objet(4, new int[]{3, 3}));
        selection.add(new objet(3, new int[]{3, 1})); // total = [6,4] dépasse budget[0]=5

        assertFalse(sac.respecteContraintes(selection));
    }
}
