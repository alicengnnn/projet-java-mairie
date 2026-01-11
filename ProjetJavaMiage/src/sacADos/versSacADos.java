package sacADos;

import equipe.Projet;
import equipe.Secteur;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/* Outils de conversion vers une instance de sac à dos multidimensionnel.
 Trois options (cf. énoncé) :
 1) Budgets sur les 3 types de coûts (éco, social, env) -> dimension = 3
 2) Budgets sur les 5 secteurs et seul le coût économique compte -> dimension = 5
 3) Chargement d'instances benchmark au format Drake (2015). */
public final class versSacADos {

    private versSacADos() {}

    // Option 1 : budgets sur (eco, social, env). 
    /**
     * Méthode.
     *
     * @param projets 
     * @param budgets3 
     * @return 
     */
    public static sacADos depuisProjetsBudgetsParCouts(List<Projet> projets, int[] budgets3) {
       /**
        * Constructeur.
        *
        * @param 3 
        */
        if (budgets3 == null || budgets3.length != 3) {
            throw new IllegalArgumentException("budgets3 doit être de longueur 3");
        }
        sacADos sac = new sacADos(budgets3);
        if (projets == null) return sac;

       /**
        * Constructeur.
        *
        * @param projets 
        */
        for (Projet p : projets) {
            if (p == null) continue;
            int utilite = (int) Math.round(p.getBenefice());
            int[] couts = new int[] {
                    (int) Math.round(p.getCoutEconomique()),
                    (int) Math.round(p.getCoutSocial()),
                    (int) Math.round(p.getCoutEnvironnemental())
            };
            // On ne garde que les projets complets
            if (p.estComplet()) {
                sac.ajouterObjet(new objet(utilite, couts));
            }
        }
        return sac;
    }

    //Option 2 : budgets sur les 5 secteurs, seul le coût économique est utilisé.
    /**
     * Méthode.
     *
     * @param projets 
     * @param budgets5 
     * @return 
     */
    public static sacADos depuisProjetsBudgetsParSecteurs(List<Projet> projets, int[] budgets5) {
       /**
        * Constructeur.
        *
        * @param 5 
        */
        if (budgets5 == null || budgets5.length != 5) {
            throw new IllegalArgumentException("budgets5 doit être de longueur 5 (sport, sante, education, culture, attractivite)");
        }
        sacADos sac = new sacADos(budgets5);
        if (projets == null) return sac;

       /**
        * Constructeur.
        *
        * @param projets 
        */
        for (Projet p : projets) {
            if (p == null || !p.estComplet()) continue;

            int utilite = (int) Math.round(p.getBenefice());
            int coutEco = (int) Math.round(p.getCoutEconomique());

            int[] couts = new int[5];
            couts[indexSecteur(p.getSecteur())] = coutEco;

            sac.ajouterObjet(new objet(utilite, couts));
        }
        return sac;
    }

    // Option 3 : Lecture d'un fichier 
    /**
     * Méthode.
     *
     * @param file 
     * @return 
     * @throws IOException 
     */
    public static sacADos depuisFichierBenchmark(Path file) throws IOException {
        if (file == null) throw new IllegalArgumentException("file nulle");

        List<String> tokens = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(file)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                // certains fichiers ont des séparateurs multiples
                for (String t : line.split("\\s+")) {
                    if (!t.isBlank()) tokens.add(t);
                }
            }
        }

        int idx = 0;
        if (tokens.size() < 3) throw new IOException("Format benchmark invalide (trop court).");

        int n = Integer.parseInt(tokens.get(idx++));
        int k = Integer.parseInt(tokens.get(idx++));
        Integer.parseInt(tokens.get(idx++)); // valeur optimale (0 si inconnue), non utilisée ici

        if (n <= 0 || k <= 0) throw new IOException("n ou k invalide dans le benchmark.");

        int[] utilites = new int[n];
        for (int i = 0; i < n; i++) utilites[i] = Integer.parseInt(tokens.get(idx++));

        int[][] couts = new int[k][n];
       /**
        * Constructeur.
        *
        * @param dim++ 
        */
        for (int dim = 0; dim < k; dim++) {
           /**
            * Constructeur.
            *
            * @param i++ 
            */
            for (int i = 0; i < n; i++) {
                couts[dim][i] = Integer.parseInt(tokens.get(idx++));
            }
        }

        int[] budgets = new int[k];
        for (int dim = 0; dim < k; dim++) budgets[dim] = Integer.parseInt(tokens.get(idx++));

        sacADos sac = new sacADos(budgets);
       /**
        * Constructeur.
        *
        * @param i++ 
        */
        for (int i = 0; i < n; i++) {
            int[] c = new int[k];
            for (int dim = 0; dim < k; dim++) c[dim] = couts[dim][i];
            sac.ajouterObjet(new objet(utilites[i], c));
        }

        return sac;
    }

    /**
     * Méthode.
     *
     * @param s 
     * @return 
     */
    private static int indexSecteur(Secteur s) {
       /**
        * Méthode.
        *
        * @param s 
        * @return 
        */
        return switch (s) {
            case SPORT -> 0;
            case SANTE -> 1;
            case EDUCATION -> 2;
            case CULTURE -> 3;
            case ATTRACTIVITE_ECONOMIQUE -> 4;
        };
    }
}
