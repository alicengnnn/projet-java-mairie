// Projet de Martin Ballot et Minh Nhu Alice Nguyen


package app;

import equipe.*;
import sacADos.*;
import solveur.glouton.*;
import solveur.hillClimbingSolver;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;



public class Main {

    private static final Scanner in = new Scanner(System.in);

    /**
     * Méthode.
     *
     * @param args 
     */
    public static void main(String[] args) {
        System.out.println("=== Projet Java : Gestion des budgets d'une ville ===");

        // On construit une  équipe municipale minimale
        Elu elu = new Elu("Martin", "Ballot", 45);

        List<Expert> experts = List.of(
                new Expert("Nguyen", "Alice", 38, List.of(Secteur.SPORT, Secteur.EDUCATION)),
                new Expert("Li", "Christian", 41, List.of(Secteur.SANTE, Secteur.CULTURE)),
                new Expert("Duong", "William", 36, List.of(Secteur.ATTRACTIVITE_ECONOMIQUE, Secteur.CULTURE))
        );

        List<Evaluateur> evaluateurs = List.of(
                new Evaluateur("Baudoux", "Charles", 50, TypeCout.ECONOMIQUE),
                new Evaluateur("Xie", "Danvy", 42, TypeCout.SOCIAL),
                new Evaluateur("Gilbert", "Hugo", 34, TypeCout.ENVIRONNEMENTAL)
        );

        EquipeMunicipale equipe = new EquipeMunicipale(elu, evaluateurs, experts, 42L, 100, 200);

        List<Projet> projets = new ArrayList<>();
        sacADos instance = null;

        while (true) {
            System.out.println();
            System.out.println("Menu :");
            System.out.println(" 1) Executer un cycle de simulation (generer des projets)");
            System.out.println(" 2) Afficher les projets etudies");
            System.out.println(" 3) Convertir les projets en instance SacADos (budgets par couts)");
            System.out.println(" 4) Convertir les projets en instance SacADos (budgets par secteurs, cout eco seul)");
            System.out.println(" 5) Charger une fichier");
            System.out.println(" 6) Resoudre l'instance courante (Glouton ajout)");
            System.out.println(" 7) Resoudre l'instance courante (Glouton retrait)");
            System.out.println(" 8) Resoudre l'instance courante (Hill Climbing, depart glouton ajout)");
            System.out.println(" 0) Quitter");

            int choix = lireInt("Votre choix : ", 0, 8);

            try {
                switch (choix) {
                    case 1 -> {
                        int n = lireInt("Combien de projets generer ? ", 1, 10_000);
                        List<Projet> nouveaux = equipe.executerCycle(n);
                        projets.addAll(nouveaux);
                        System.out.println("OK. Projets generes: " + nouveaux.size());
                    }
                    case 2 -> {
                        if (projets.isEmpty()) {
                            System.out.println("Aucun projet pour l'instant.");
                        } else {
                            System.out.println("Projets etudies (" + projets.size() + "):");
                            for (int i = 0; i < projets.size(); i++) {
                                System.out.println(" " + (i + 1) + ") " + projets.get(i));
                            }
                        }
                    }
                    case 3 -> {
                        int bEco = lireInt("Budget economique : ", 0, Integer.MAX_VALUE);
                        int bSoc = lireInt("Budget social : ", 0, Integer.MAX_VALUE);
                        int bEnv = lireInt("Budget environnemental : ", 0, Integer.MAX_VALUE);
                        instance = versSacADos.depuisProjetsBudgetsParCouts(projets, new int[]{bEco, bSoc, bEnv});
                        System.out.println("Instance creee: dimension=" + instance.getDimension() +
                                ", nbObjets=" + instance.getObjets().size());
                    }
                    case 4 -> {
                        System.out.println("Ordre des budgets: SPORT, SANTE, EDUCATION, CULTURE, ATTRACTIVITE_ECONOMIQUE");
                        int[] b = new int[5];
                        b[0] = lireInt("Budget SPORT : ", 0, Integer.MAX_VALUE);
                        b[1] = lireInt("Budget SANTE : ", 0, Integer.MAX_VALUE);
                        b[2] = lireInt("Budget EDUCATION : ", 0, Integer.MAX_VALUE);
                        b[3] = lireInt("Budget CULTURE : ", 0, Integer.MAX_VALUE);
                        b[4] = lireInt("Budget ATTRACTIVITE_ECONOMIQUE : ", 0, Integer.MAX_VALUE);

                        instance = versSacADos.depuisProjetsBudgetsParSecteurs(projets, b);
                        System.out.println("Instance creee: dimension=" + instance.getDimension() +
                                ", nbObjets=" + instance.getObjets().size());
                    }
                    case 5 -> {
                        String p = lireString("Chemin du fichier benchmark : ");
                        instance = versSacADos.depuisFichierBenchmark(Path.of(p));
                        System.out.println("Benchmark charge: dimension=" + instance.getDimension() +
                                ", nbObjets=" + instance.getObjets().size());
                    }
                    case 6 -> {
                        verifierInstance(instance);
                        Comparator<objet> comp = choisirComparateur();
                        gloutonAjoutSolver solver = new gloutonAjoutSolver();
                        List<objet> sol = solver.solve(instance, comp);
                        
                        
                        afficherSolution(instance, sol);
                        afficherProjetsSelectionnes(instance, sol, projets);

                    }
                    case 7 -> {
                        verifierInstance(instance);
                        Comparator<objet> compRetrait = choisirComparateur();
                        Comparator<objet> compAjout = choisirComparateur();
                        gloutonRetraitSolver solver = new gloutonRetraitSolver();
                        List<objet> sol = solver.solve(instance, compRetrait, compAjout);
                        afficherSolution(instance, sol);
                        afficherProjetsSelectionnes(instance, sol, projets);
                    }
                    case 8 -> {
                        verifierInstance(instance);
                        Comparator<objet> comp = choisirComparateur();
                        gloutonAjoutSolver glouton = new gloutonAjoutSolver();
                        List<objet> depart = glouton.solve(instance, comp);

                        hillClimbingSolver hc = new hillClimbingSolver();
                        List<objet> sol = hc.solve(instance, depart);
                        afficherSolution(instance, sol);
                        afficherProjetsSelectionnes(instance, sol, projets);
                    }
                    case 0 -> {
                        System.out.println("Merci et à bientôt !");
                        return;
                    }
                }
            } catch (IllegalArgumentException | IOException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }

    /**
     * Méthode.
     *
     * @param instance 
     */
    private static void verifierInstance(sacADos instance) {
        if (instance == null) throw new IllegalArgumentException("Aucune instance courante. Creez/chargez une instance d'abord.");
        if (instance.getObjets().isEmpty()) throw new IllegalArgumentException("Instance vide (0 objet).");
    }

    /**
     * Méthode.
     *
     * @return 
     */
    private static Comparator<objet> choisirComparateur() {
        System.out.println("Choix du critere :");
        System.out.println(" 1) fP = utilite / somme(couts)");
        System.out.println(" 2) fmax = utilite / max(couts)");
        int c = lireInt("Votre choix : ", 1, 2);
        return switch (c) {
            case 1 -> new comparateurFP();
            case 2 -> new comparateurFMax();
            default -> new comparateurFP();
        };
    }

    /**
     * Méthode.
     *
     * @param sac 
     * @param sol 
     */
    private static void afficherSolution(sacADos sac, List<objet> sol) {
        int utilite = sac.utiliteTotale(sol);
        boolean ok = sac.respecteContraintes(sol);

        int[] coutsTot = new int[sac.getDimension()];
        for (objet o : sol) {
            int[] c = o.getCouts();
            for (int i = 0; i < coutsTot.length; i++) coutsTot[i] += c[i];
        }

        System.out.println("--- Solution ---");
        System.out.println("Nombre d'objets : " + sol.size());
        System.out.println("Utilite totale  : " + utilite);
        System.out.println("Couts totaux    : " + Arrays.toString(coutsTot));
        System.out.println("Budgets         : " + Arrays.toString(sac.getBudgets()));
        System.out.println("Admissible ?    : " + ok);
    }
    
    /**
     * Méthode.
     *
     * @param instance 
     * @param sol 
     * @param projets 
     */
    private static void afficherProjetsSelectionnes(sacADos instance, List<objet> sol, List<Projet> projets) {
        System.out.println("\n=== Projets sélectionnés ===");

        if (sol == null || sol.isEmpty()) {
            System.out.println("Aucun projet sélectionné.");
            return;
        }

        if (projets == null || projets.isEmpty()) {
            System.out.println("Impossible d'afficher les projets (instance benchmark ou aucun projet généré).");
            return;
        }

        List<objet> tous = instance.getObjets();

        for (objet o : sol) {
            int index = tous.indexOf(o);
            if (index >= 0 && index < projets.size()) {
                Projet p = projets.get(index);
                System.out.println("- " + p.getTitre() + " (" + p.getSecteur() + ")");
            }
        }
    }

    /**
     * Méthode.
     *
     * @param invite 
     * @param min 
     * @param max 
     * @return 
     */
    private static int lireInt(String invite, int min, int max) {
        while (true) {
            System.out.print(invite);
            String s = in.nextLine().trim();
            try {
                int v = Integer.parseInt(s);
                if (v < min || v > max) {
                    System.out.println("Veuillez entrer un entier dans [" + min + ", " + max + "].");
                    continue;
                }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Entier invalide.");
            }
        }
    }

    /**
     * Méthode.
     *
     * @param invite 
     * @return 
     */
    private static String lireString(String invite) {
        while (true) {
            System.out.print(invite);
            String s = in.nextLine();
            if (s != null && !s.isBlank()) return s.trim();
            System.out.println("Saisie vide.");
        }
    }
}
