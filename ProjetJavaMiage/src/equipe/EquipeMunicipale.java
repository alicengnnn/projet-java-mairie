package equipe;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/**
 * Une équipe municipale regroupe : 1 élu, 3 évaluateurs (éco/social/env) et une liste d'experts.
 * Un cycle :
 *  - des experts proposent des projets
 *  - chaque évaluateur renseigne son coût
 *  - l'élu renseigne le bénéfice
 *  - le projet complet est ajouté à la liste de projets étudiés
 */
public class EquipeMunicipale {

    private final Elu elu;
    private final List<Evaluateur> evaluateurs; // attendus: 3, spécialités distinctes
    private final List<Expert> experts;

    private final Random rng;
    private final List<Projet> projetsEtudies = new ArrayList<>();

    // Paramètres stochastiques simples (modifiables)
    private final int coutMax;      // borne supérieure des coûts tirés au hasard
    private final int beneficeMax;  // borne supérieure du bénéfice tiré au hasard

    public EquipeMunicipale(Elu elu,
                            List<Evaluateur> evaluateurs,
                            List<Expert> experts,
                            long seed,
                            int coutMax,
                            int beneficeMax) {
        this.elu = Objects.requireNonNull(elu);
        this.evaluateurs = new ArrayList<>(Objects.requireNonNull(evaluateurs));
        this.experts = new ArrayList<>(Objects.requireNonNull(experts));
        if (this.evaluateurs.isEmpty()) throw new IllegalArgumentException("evaluateurs vides");
        if (this.experts.isEmpty()) throw new IllegalArgumentException("experts vides");
        if (coutMax <= 0 || beneficeMax <= 0) throw new IllegalArgumentException("bornes invalides");
        this.rng = new Random(seed);
        this.coutMax = coutMax;
        this.beneficeMax = beneficeMax;
    }

    /**
     * Retourne projetsetudies.
     *
     * @return 
     */
    public List<Projet> getProjetsEtudies() {
        return new ArrayList<>(projetsEtudies);
    }

    /**
     * Méthode.
     *
     * @param nbProjets 
     * @return 
     */
    public List<Projet> executerCycle(int nbProjets) {
        if (nbProjets <= 0) throw new IllegalArgumentException("nbProjets <= 0");
        List<Projet> nouveaux = new ArrayList<>();

       /**
        * Constructeur.
        *
        * @param i++ 
        */
        for (int i = 0; i < nbProjets; i++) {
            Expert expert = experts.get(rng.nextInt(experts.size()));
            Projet p = expert.proposerProjetAleatoire(rng);

           /**
            * Constructeur.
            *
            * @param evaluateurs 
            */
            for (Evaluateur ev : evaluateurs) {
                double cout = 1 + rng.nextInt(coutMax);
                ev.evaluer(p, cout);
            }

            double benef = 1 + rng.nextInt(beneficeMax);
            elu.attribuerBenefice(p, benef);

            if (p.estComplet()) {
                projetsEtudies.add(p);
                nouveaux.add(p);
            }
        }

        return nouveaux;
    }
}
