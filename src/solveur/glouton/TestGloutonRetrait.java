package solveur.glouton;

import java.util.ArrayList;
import java.util.List;
import sacADos.Objet;
import solveur.glouton.GloutonAjoutComparator;
import solveur.glouton.GloutonAjoutSolver;
import solveur.glouton.GloutonRetraitSolver;

public class TestGloutonRetrait {
	
	    public static void main(String[] args) {
	        // Décommente les tests que tu veux lancer :

	        //testR1_solutionDejaAdmissible();
	       //testR2_unObjetDepasseBudgetEco();
	        //testR3_deuxObjetsPasEnsembleEnv();
	        //testR4_budgetEcoLimitant();
	        //testR5_listeObjetsVide();
	        //testR6_budgetsTousZero();
	        //testR7_objetsCoutsNuls();
	    	//testR8_budgetEnvLimitant();
	        //testR9_budgetSocLimitant();
	        //testR10_ordreGloutonRetraitSuivantInteret();
	    	//testR11_memeInteretCoutsDifferents();
	        //testR12_objetsEconomiquesMaisPolluants();
	        //testR13_objetsVertsMaisChers();
	        //testR14_objetsTresCouteuxSocialement();
	        //testR15_objetUtiliteNulle();
	    }

	    // petit helper pour créer facilement un solver Retrait
	    private static GloutonRetraitSolver makeRetraitSolver() {
	        GloutonAjoutComparator compAjout = new GloutonAjoutComparator();
	        GloutonAjoutSolver ajoutSolver = new GloutonAjoutSolver(compAjout);
	        return new GloutonRetraitSolver(ajoutSolver);
	    }

	    /* =======================
	       R1 – Solution déjà admissible
	       ======================= */
	    public static void testR1_solutionDejaAdmissible() {
	        System.out.println("===== R1 : Solution déjà admissible (rien à retirer) =====");

	        GloutonRetraitSolver retraitSolver = makeRetraitSolver();

	        int[] budgets = {10, 10, 10};

	        Objet o1 = new Objet(10, new int[]{3, 2, 1});
	        Objet o2 = new Objet(8,  new int[]{2, 3, 1});
	        // Sommes : eco=5, env=5, soc=2 -> OK

	        List<Objet> objets = new ArrayList<>();
	        objets.add(o1);
	        objets.add(o2);

	        List<Objet> solution = retraitSolver.solve(objets, budgets);

	        System.out.println("Budgets : [10,10,10]");
	        System.out.println("Solution (taille=" + solution.size() + ")");

	        for (Objet sel : solution) {
	            int[] c = sel.getCouts();
	            System.out.println("  -> id=" + sel.getId() + ", u=" + sel.getUtilite() +
	                    ", c=[" + c[0] + "," + c[1] + "," + c[2] + "]");
	        }

	        boolean ok = solution.size() == 2
	                && solution.contains(o1)
	                && solution.contains(o2);

	        System.out.println(ok
	                ? "RESULTAT R1 : OK ✅ (aucun retrait, tous les objets sont gardés)"
	                : "RESULTAT R1 : ERREUR ❌ (la solution devrait contenir les deux objets)");
	        System.out.println("===========================================================\n");
	    }

	    /* =======================
	       R2 – Un objet dépasse le budget économique
	       ======================= */
	    public static void testR2_unObjetDepasseBudgetEco() {
	        System.out.println("===== R2 : Un seul objet dépasse le budget économique =====");

	        GloutonRetraitSolver retraitSolver = makeRetraitSolver();

	        int[] budgets = {5, 10, 10}; // B0 petit
	        Objet o = new Objet(10, new int[]{6, 2, 3}); // eco = 6 > 5

	        List<Objet> objets = new ArrayList<>();
	        objets.add(o);

	        List<Objet> solution = retraitSolver.solve(objets, budgets);

	        System.out.println("Budgets : [5,10,10]");
	        System.out.println("Solution (taille=" + solution.size() + ")");

	        if (solution.isEmpty()) {
	            System.out.println("RESULTAT R2 : OK ✅ (aucun objet ne doit être sélectionné)");
	        } else {
	            System.out.println("RESULTAT R2 : ERREUR ❌ (l'objet dépasse le budget et ne doit pas être pris)");
	        }
	        System.out.println("===========================================================\n");
	    }

	    /* =======================
	       R3 – Deux objets : chacun passe seul, pas ensemble (env)
	       On veut garder le plus intéressant selon fmv/comparateur.
	       ======================= */
	    public static void testR3_deuxObjetsPasEnsembleEnv() {
	        System.out.println("===== R3 : Deux objets, env limitant, un seul doit rester =====");

	        GloutonRetraitSolver retraitSolver = makeRetraitSolver();

	        int[] budgets = {5, 5, 5}; // on limite surtout l'environnemental

	        int[] couts1 = {2, 4, 1}; // env = 4
	        int[] couts2 = {2, 2, 1}; // env = 2

	        Objet o1 = new Objet(10, couts1); // plus "polluant"
	        Objet o2 = new Objet(8,  couts2);

	        // Individuellement : chacun passe
	        // Ensemble : env = 6 > 5 -> pas possible de garder les deux
	        List<Objet> objets = new ArrayList<>();
	        objets.add(o1);
	        objets.add(o2);

	        List<Objet> solution = retraitSolver.solve(objets, budgets);

	        System.out.println("Budgets : [5,5,5]");
	        System.out.println("Solution (taille=" + solution.size() + ")");
	        for (Objet sel : solution) {
	            int[] c = sel.getCouts();
	            System.out.println("  -> id=" + sel.getId() + ", u=" + sel.getUtilite() +
	                    ", c=[" + c[0] + "," + c[1] + "," + c[2] + "]");
	        }

	        boolean ok = solution.size() == 1 && solution.contains(o2) && !solution.contains(o1);

	        System.out.println(ok
	                ? "RESULTAT R3 : OK ✅ (un seul objet gardé, celui qui respecte mieux l'env/budgets)"
	                : "RESULTAT R3 : ERREUR ❌ (seul o2 devrait être dans la solution)");
	        System.out.println("===========================================================\n");
	    }

	    /* =======================
	       R4 – Budget économique limitant : garder l'objet le plus rentable
	       ======================= */
	    public static void testR4_budgetEcoLimitant() {
	        System.out.println("===== R4 : Budget économique limitant, choix de l'objet le plus efficace =====");

	        GloutonRetraitSolver retraitSolver = makeRetraitSolver();

	        int[] budgets = {5, 100, 100}; // éco limité, autres très larges

	        Objet o1 = new Objet(10, new int[]{4, 0, 0}); // fmv ≈ 2.5
	        Objet o2 = new Objet(8,  new int[]{3, 0, 0}); // fmv ≈ 2.67 (plus intéressant)

	        // ensemble : eco = 7 > 5, donc on ne peut pas garder les 2
	        List<Objet> objets = new ArrayList<>();
	        objets.add(o1);
	        objets.add(o2);

	        List<Objet> solution = retraitSolver.solve(objets, budgets);

	        System.out.println("Budgets : [5,100,100]");
	        System.out.println("Solution (taille=" + solution.size() + ")");
	        for (Objet sel : solution) {
	            int[] c = sel.getCouts();
	            System.out.println("  -> id=" + sel.getId() + ", u=" + sel.getUtilite() +
	                    ", c=[" + c[0] + "," + c[1] + "," + c[2] + "]");
	        }

	        boolean ok = solution.size() == 1 && solution.contains(o2) && !solution.contains(o1);

	        System.out.println(ok
	                ? "RESULTAT R4 : OK ✅ (l'objet le plus efficace économiquement est gardé)"
	                : "RESULTAT R4 : ERREUR ❌ (seul o2 devrait être gardé)");
	        System.out.println("===========================================================\n");
	    }

	    /* =======================
	       R5 – Liste d'objets vide
	       ======================= */
	    public static void testR5_listeObjetsVide() {
	        System.out.println("===== R5 : Liste d'objets vide =====");

	        GloutonRetraitSolver retraitSolver = makeRetraitSolver();
	        int[] budgets = {10, 10, 10};
	        List<Objet> objets = new ArrayList<>();

	        List<Objet> solution = retraitSolver.solve(objets, budgets);

	        System.out.println("Solution (taille=" + solution.size() + ")");
	        System.out.println(solution.isEmpty()
	                ? "RESULTAT R5 : OK ✅ (solution vide comme attendu)"
	                : "RESULTAT R5 : ERREUR ❌ (la solution devrait être vide)");
	        System.out.println("===========================================================\n");
	    }

	    /* =======================
	       R6 – Budgets tous à zéro, coûts positifs
	       ======================= */
	    public static void testR6_budgetsTousZero() {
	        System.out.println("===== R6 : Budgets tous à zéro, coûts positifs =====");

	        GloutonRetraitSolver retraitSolver = makeRetraitSolver();
	        int[] budgets = {0, 0, 0};

	        Objet o1 = new Objet(5, new int[]{1, 0, 0});
	        Objet o2 = new Objet(8, new int[]{0, 2, 1});

	        List<Objet> objets = new ArrayList<>();
	        objets.add(o1);
	        objets.add(o2);

	        List<Objet> solution = retraitSolver.solve(objets, budgets);

	        System.out.println("Solution (taille=" + solution.size() + ")");

	        if (solution.isEmpty()) {
	            System.out.println("RESULTAT R6 : OK ✅ (aucun objet ne doit être sélectionné)");
	        } else {
	            System.out.println("RESULTAT R6 : ERREUR ❌ (aucun objet ne devrait être sélectionné)");
	        }
	        System.out.println("===========================================================\n");
	    }

	    /* =======================
	       R7 – Objets à coûts nuls, même avec budgets à zéro
	       ======================= */
	    public static void testR7_objetsCoutsNuls() {
	        System.out.println("===== R7 : Objets avec coûts nuls =====");

	        GloutonRetraitSolver retraitSolver = makeRetraitSolver();
	        int[] budgets = {0, 0, 0};

	        Objet o1 = new Objet(5,  new int[]{0, 0, 0});
	        Objet o2 = new Objet(10, new int[]{0, 0, 0});

	        List<Objet> objets = new ArrayList<>();
	        objets.add(o1);
	        objets.add(o2);

	        List<Objet> solution = retraitSolver.solve(objets, budgets);

	        System.out.println("Solution (taille=" + solution.size() + ")");
	        for (Objet sel : solution) {
	            int[] c = sel.getCouts();
	            System.out.println("  -> id=" + sel.getId() + ", u=" + sel.getUtilite() +
	                    ", c=[" + c[0] + "," + c[1] + "," + c[2] + "]");
	        }

	        boolean ok = solution.size() == 2 && solution.contains(o1) && solution.contains(o2);

	        System.out.println(ok
	                ? "RESULTAT R7 : OK ✅ (tous les objets à coût nul sont gardés)"
	                : "RESULTAT R7 : ERREUR ❌ (les objets à coût nul devraient tous être sélectionnés)");
	        System.out.println("===========================================================\n");
	    }
	    /* =======================
	       R8 – Budget environnemental limitant
	       ======================= */
	    public static void testR8_budgetEnvLimitant() {
	        System.out.println("===== R8 : Budget environnemental limitant =====");

	        GloutonRetraitSolver retraitSolver = makeRetraitSolver();

	        // B1 (env) petit, le reste très large
	        int[] budgets = {100, 5, 100};

	        // Deux objets, l'un très polluant, l'autre raisonnable
	        Objet o1 = new Objet(10, new int[]{1, 6, 1}); // env = 6 > B1
	        Objet o2 = new Objet(8,  new int[]{1, 3, 1}); // env = 3 <= B1

	        List<Objet> objets = new ArrayList<>();
	        objets.add(o1);
	        objets.add(o2);

	        List<Objet> solution = retraitSolver.solve(objets, budgets);

	        System.out.println("Budgets : [100,5,100]");
	        System.out.println("Solution (taille=" + solution.size() + ")");
	        for (Objet sel : solution) {
	            int[] c = sel.getCouts();
	            System.out.println("  -> id=" + sel.getId() + ", u=" + sel.getUtilite() +
	                    ", c=[" + c[0] + "," + c[1] + "," + c[2] + "]");
	        }

	        boolean ok = solution.size() == 1 && solution.contains(o2) && !solution.contains(o1);

	        System.out.println(ok
	                ? "RESULTAT R8 : OK ✅ (c'est bien l'env qui bloque, seul l'objet peu polluant est gardé)"
	                : "RESULTAT R8 : ERREUR ❌ (l'objet o1 ne devrait pas être gardé)");
	        System.out.println("===========================================================\n");
	    }

	    /* =======================
	       R9 – Budget social limitant
	       ======================= */
	    public static void testR9_budgetSocLimitant() {
	        System.out.println("===== R9 : Budget social limitant =====");

	        GloutonRetraitSolver retraitSolver = makeRetraitSolver();

	        // B2 (social) petit, les autres larges
	        int[] budgets = {100, 100, 5};

	        Objet o1 = new Objet(10, new int[]{1, 1, 6}); // soc = 6 > 5
	        Objet o2 = new Objet(8,  new int[]{1, 1, 3}); // soc = 3 <= 5

	        List<Objet> objets = new ArrayList<>();
	        objets.add(o1);
	        objets.add(o2);

	        List<Objet> solution = retraitSolver.solve(objets, budgets);

	        System.out.println("Budgets : [100,100,5]");
	        System.out.println("Solution (taille=" + solution.size() + ")");
	        for (Objet sel : solution) {
	            int[] c = sel.getCouts();
	            System.out.println("  -> id=" + sel.getId() + ", u=" + sel.getUtilite() +
	                    ", c=[" + c[0] + "," + c[1] + "," + c[2] + "]");
	        }

	        boolean ok = solution.size() == 1 && solution.contains(o2) && !solution.contains(o1);

	        System.out.println(ok
	                ? "RESULTAT R9 : OK ✅ (c'est bien le budget social qui bloque o1)"
	                : "RESULTAT R9 : ERREUR ❌ (l'objet socialement trop cher ne devrait pas être pris)");
	        System.out.println("===========================================================\n");
	    }

	    /* =======================
	       R10 – Ordre des objets selon fmv (budgets larges)
	       ======================= */
	    public static void testR10_ordreGloutonRetraitSuivantInteret() {
	        System.out.println("===== R10 : Ordre Retrait selon fmv (budgets larges) =====");

	        GloutonRetraitSolver retraitSolver = makeRetraitSolver();

	        int[] budgets = {100, 100, 100}; // pas de retrait nécessaire, on regarde juste l'ordre initial

	        // On choisit 3 objets avec des profils différents
	        Objet oA = new Objet(10, new int[]{3, 3, 2}); // assez intéressant
	        Objet oB = new Objet(9,  new int[]{3, 3, 3}); // moins intéressant
	        Objet oC = new Objet(8,  new int[]{1, 4, 1}); // intermédiaire

	        List<Objet> objets = new ArrayList<>();
	        objets.add(oB);
	        objets.add(oA);
	        objets.add(oC);

	        List<Objet> solution = retraitSolver.solve(objets, budgets);

	        System.out.println("Budgets : [100,100,100]");
	        System.out.println("Solution (taille=" + solution.size() + ")");
	        for (Objet sel : solution) {
	            int[] c = sel.getCouts();
	            System.out.println("  -> id=" + sel.getId() + ", u=" + sel.getUtilite() +
	                    ", c=[" + c[0] + "," + c[1] + "," + c[2] + "]");
	        }

	        // Ici, il n'y a pas de retrait, on veut juste vérifier
	        // que l'ordre final suit le même genre d'intéressement que pour Ajout
	        boolean ok = solution.size() == 3
	                && solution.contains(oA)
	                && solution.contains(oB)
	                && solution.contains(oC);
	        
	        System.out.println(ok
	                ? "RESULTAT R10 : OK ✅ (aucun budget ne limite, tous les objets sont pris)"
	                : "RESULTAT R10 : ERREUR ❌ (tous les objets devraient être dans la solution)");
	        System.out.println("===========================================================\n");
	    }

	    /* =======================
	       R11 – Même intéressement global, env plus faible privilégié
	       ======================= */
	    public static void testR11_memeInteretCoutsDifferents() {
	        System.out.println("===== R11 : Même fmv, coûts différents, tie-breaker env/soc =====");

	        GloutonRetraitSolver retraitSolver = makeRetraitSolver();

	        int[] budgets = {100, 100, 100};

	        int[] couts1 = {3, 4, 4};
	        int[] couts2 = {2, 3, 4};

	        Objet o1 = new Objet(10, couts1); // même utilité et "taille globale"
	        Objet o2 = new Objet(10, couts2);

	        List<Objet> objets = new ArrayList<>();
	        objets.add(o2);
	        objets.add(o1);

	        List<Objet> solution = retraitSolver.solve(objets, budgets);

	        System.out.println("Budgets : [100,100,100]");
	        System.out.println("Solution (taille=" + solution.size() + ")");
	        for (Objet sel : solution) {
	            int[] c = sel.getCouts();
	            System.out.println("  -> id=" + sel.getId() + ", u=" + sel.getUtilite() +
	                    ", c=[" + c[0] + "," + c[1] + "," + c[2] + "]");
	        }

	        // Ici, encore une fois, pas de retrait, mais on veut vérifier
	        // que le comportement du comparateur reste cohérent (si jamais utilisé dans Retrait)
	        boolean ok = solution.size() == 2;

	        System.out.println(ok
	                ? "RESULTAT R11 : OK ✅ (les deux objets sont pris, budgets non limitants)"
	                : "RESULTAT R11 : ERREUR ❌ (les deux objets devraient être pris)");
	        System.out.println("===========================================================\n");
	    }

	    /* =======================
	       R12 – Objets "économiques mais polluants"
	       ======================= */
	    public static void testR12_objetsEconomiquesMaisPolluants() {
	        System.out.println("===== R12 : Objets économiques mais très polluants =====");

	        GloutonRetraitSolver retraitSolver = makeRetraitSolver();

	        // B0 grand, B1 petit, B2 grand
	        int[] budgets = {100, 5, 100};

	        Objet o1 = new Objet(10, new int[]{1, 4, 1}); // passe
	        Objet o2 = new Objet(9,  new int[]{1, 4, 1}); // passe seul, mais ensemble : env = 8 > 5

	        List<Objet> objets = new ArrayList<>();
	        objets.add(o1);
	        objets.add(o2);

	        List<Objet> solution = retraitSolver.solve(objets, budgets);

	        System.out.println("Budgets : [100,5,100]");
	        System.out.println("Solution (taille=" + solution.size() + ")");
	        for (Objet sel : solution) {
	            int[] c = sel.getCouts();
	            System.out.println("  -> id=" + sel.getId() + ", u=" + sel.getUtilite() +
	                    ", c=[" + c[0] + "," + c[1] + "," + c[2] + "]");
	        }

	        boolean ok = solution.size() == 1; // un seul peut être gardé

	        System.out.println(ok
	                ? "RESULTAT R12 : OK ✅ (le budget environnemental empêche de tout prendre)"
	                : "RESULTAT R12 : ERREUR ❌ (on ne devrait pas garder les deux objets)");
	        System.out.println("===========================================================\n");
	    }

	    /* =======================
	       R13 – Objets "verts mais chers"
	       ======================= */
	    public static void testR13_objetsVertsMaisChers() {
	        System.out.println("===== R13 : Objets verts mais chers économiquement =====");

	        GloutonRetraitSolver retraitSolver = makeRetraitSolver();

	        // B0 petit (éco), B1 grand, B2 grand
	        int[] budgets = {5, 100, 100};

	        Objet o1 = new Objet(10, new int[]{4, 1, 1});
	        Objet o2 = new Objet(9,  new int[]{3, 1, 1});

	        // ensemble : eco = 7 > 5 -> on ne peut pas garder les deux
	        List<Objet> objets = new ArrayList<>();
	        objets.add(o1);
	        objets.add(o2);

	        List<Objet> solution = retraitSolver.solve(objets, budgets);

	        System.out.println("Budgets : [5,100,100]");
	        System.out.println("Solution (taille=" + solution.size() + ")");
	        for (Objet sel : solution) {
	            int[] c = sel.getCouts();
	            System.out.println("  -> id=" + sel.getId() + ", u=" + sel.getUtilite() +
	                    ", c=[" + c[0] + "," + c[1] + "," + c[2] + "]");
	        }

	        boolean ok = solution.size() == 1;

	        System.out.println(ok
	                ? "RESULTAT R13 : OK ✅ (le budget économique limite, on ne garde pas tout)"
	                : "RESULTAT R13 : ERREUR ❌ (un seul objet devrait être gardé)");
	        System.out.println("===========================================================\n");
	    }

	    /* =======================
	       R14 – Objets très coûteux socialement
	       ======================= */
	    public static void testR14_objetsTresCouteuxSocialement() {
	        System.out.println("===== R14 : Objets très coûteux socialement =====");

	        GloutonRetraitSolver retraitSolver = makeRetraitSolver();

	        // B2 (social) relativement petit
	        int[] budgets = {100, 100, 5};

	        Objet o1 = new Objet(10, new int[]{1, 1, 4});
	        Objet o2 = new Objet(9,  new int[]{1, 1, 3});

	        // ensemble : soc = 7 > 5
	        List<Objet> objets = new ArrayList<>();
	        objets.add(o1);
	        objets.add(o2);

	        List<Objet> solution = retraitSolver.solve(objets, budgets);

	        System.out.println("Budgets : [100,100,5]");
	        System.out.println("Solution (taille=" + solution.size() + ")");
	        for (Objet sel : solution) {
	            int[] c = sel.getCouts();
	            System.out.println("  -> id=" + sel.getId() + ", u=" + sel.getUtilite() +
	                    ", c=[" + c[0] + "," + c[1] + "," + c[2] + "]");
	        }

	        boolean ok = solution.size() == 1;

	        System.out.println(ok
	                ? "RESULTAT R14 : OK ✅ (le budget social empêche de tout garder)"
	                : "RESULTAT R14 : ERREUR ❌ (on ne devrait pas garder les deux)");
	        System.out.println("===========================================================\n");
	    }

	    /* =======================
	       R15 – Objet avec utilité nulle
	       ======================= */
	    public static void testR15_objetUtiliteNulle() {
	        System.out.println("===== R15 : Objet avec utilité nulle =====");

	        GloutonRetraitSolver retraitSolver = makeRetraitSolver();

	        int[] budgets = {10, 10, 10};

	        Objet oUtile = new Objet(10, new int[]{3, 3, 3});
	        Objet oInutile = new Objet(0, new int[]{1, 1, 1});

	        List<Objet> objets = new ArrayList<>();
	        objets.add(oUtile);
	        objets.add(oInutile);

	        List<Objet> solution = retraitSolver.solve(objets, budgets);

	        System.out.println("Budgets : [10,10,10]");
	        System.out.println("Solution (taille=" + solution.size() + ")");
	        for (Objet sel : solution) {
	            int[] c = sel.getCouts();
	            System.out.println("  -> id=" + sel.getId() + ", u=" + sel.getUtilite() +
	                    ", c=[" + c[0] + "," + c[1] + "," + c[2] + "]");
	        }

	        // On s'attend à ce que l'objet inutile ne soit jamais préféré
	        boolean ok = solution.contains(oUtile);

	        System.out.println(ok
	                ? "RESULTAT R15 : OK ✅ (l'objet d'utilité nulle n'empêche pas la prise de l'objet utile)"
	                : "RESULTAT R15 : ERREUR ❌ (l'objet à utilité nulle ne devrait pas être privilégié)");
	        System.out.println("===========================================================\n");
	    }

	

}
