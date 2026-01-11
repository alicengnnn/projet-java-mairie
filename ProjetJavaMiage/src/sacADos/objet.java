package sacADos;

import java.util.Arrays;

public class objet {

    private int utilite;
    private int[] couts;

    /**
     * Constructeur.
     *
     * @param utilite 
     * @param couts 
     */
    public objet(int utilite, int[] couts) {
    	// tests pour s'assurer de la validité d'un objet
    	if (utilite < 0) 
            throw new IllegalArgumentException("L'utilité doit être positive.");
        if (couts.length == 0)
            throw new IllegalArgumentException("Le tableau des coûts ne peut pas être vide.");
        for (int c : couts) {
            if (c < 0)
                throw new IllegalArgumentException("Tous les coûts doivent être positifs.");
        }
        // setter classique
        this.utilite = utilite;
        this.couts = couts;
    }

    
    // getters
    
    /** 
     * Retourne utilite.
     *
     * @return 
     */
    public int getUtilite() {
        return utilite;
    }

    /**
     * Retourne couts.
     *
     * @return 
     */
    public int[] getCouts() {
        return couts;
    }

    @Override
    
    /**
     * Méthode.
     *
     * @return 
     */
    public String toString() {
        return "Objet(utilité=" + utilite + ", coûts=" + Arrays.toString(couts) + ")";
    }
}
