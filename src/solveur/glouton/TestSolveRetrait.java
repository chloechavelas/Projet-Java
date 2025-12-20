package solveur.glouton;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import sacADos.Objet;
import sacADos.SacADos;

import java.util.ArrayList;
import java.util.List;

public class TestSolveRetrait {
	
	private GloutonRetraitSolver solver;
    private int[] budgets;
    private List<Objet> objets;

    @BeforeEach
    public void setUpTest() {
    	//int k=budgets.length;
        GloutonAjoutComparator compAjout = new GloutonAjoutComparator(3);
        GloutonAjoutSolver ajoutSolver = new GloutonAjoutSolver(compAjout);
        solver = new GloutonRetraitSolver(ajoutSolver);       
    }

    @Test
    public void testRetraitFonctionne() { 
    	
    	budgets = new int[]{10, 10, 10};

        objets = new ArrayList<>();
        Objet o1=new Objet(10, new int[]{5, 3, 2});
        Objet o2=new Objet(8,  new int[]{4, 4, 4});
        Objet o3 = new Objet(5,  new int[]{3, 2, 1});
        Objet o4=new Objet(12, new int[]{8, 7, 6});
        objets.add(o1);
        objets.add(o2);
        objets.add(o3);
        objets.add(o4);
        SacADos sac = new SacADos(budgets.length, budgets, objets);
        

        SacADos solution = solver.solve(sac);


        assertNotNull(solution);

        int[] total = {0,0,0};
        for (Objet o : solution.getObjets()) {
            total[0] += o.getCouts()[0];
            total[1] += o.getCouts()[1];
            total[2] += o.getCouts()[2];
        }

        assertTrue(total[0]<=budgets[0]);
        assertTrue(total[1]<= budgets[1]);
        assertTrue(total[2]<=budgets[2]);
        assertTrue(solution.getObjets().contains(o1));
        assertTrue(solution.getObjets().contains(o2));
    }
    // R1 – solution déjà admissible (rien à retirer)
    @Test
    public void solutionDejaAdmissible() {
        int[] budgets = {10, 10, 10};

        objets = new ArrayList<>();
        Objet o1 = new Objet(10, new int[]{3, 2, 1});
        Objet o2 = new Objet(8,  new int[]{2, 3, 1});
        objets.add(o1);
        objets.add(o2);

        SacADos sac = new SacADos(budgets.length, budgets, objets);
        SacADos solution=solver.solve(sac);

        assertEquals(2, solution.getObjets().size());
        assertTrue(solution.getObjets().contains(o1));
        assertTrue(solution.getObjets().contains(o2));
    }
    
    /** un seul objet dépasse le budget économique → solution vide*/
    @Test
    public void unObjetDepasseBudgetEco() {
        int[] budgets = {5, 10, 10}; // B0 petit
        objets = new ArrayList<>();
        Objet o = new Objet(10, new int[]{6, 2, 3}); // eco = 6 > 5
        objets.add(o);

        SacADos sac = new SacADos(budgets.length, budgets, objets);
        SacADos solution=solver.solve(sac);

        assertTrue(solution.getObjets().isEmpty());
    }


    /** Deux objets : chacun passe seul, pas ensemble (env limitant) */
    @Test
    public void deuxObjetsPasEnsembleEnv() {
        int[] budgets = {5, 5, 5};

        Objet o1 = new Objet(10, new int[]{2, 4, 1}); // env = 4
        Objet o2 = new Objet(8,  new int[]{2, 2, 1}); // env = 2

        List<Objet> objets = new ArrayList<>();
        objets.add(o1);
        objets.add(o2);

        SacADos sac = new SacADos(budgets.length, budgets, objets);
        SacADos solution=solver.solve(sac);

        assertEquals(1, solution.getObjets().size());
        assertTrue(solution.getObjets().contains(o2));  // le moins polluant
        assertFalse(solution.getObjets().contains(o1));
    }

    /** Budget économique limitant : garder l’objet le plus intéressant */
    @Test
    public void budgetEcoLimitant() {
        int[] budgets = {5, 100, 100};

        Objet o1 = new Objet(10, new int[]{4, 1, 1});
        Objet o2 = new Objet(8,  new int[]{3, 1, 1});

        List<Objet> objets = new ArrayList<>();
        objets.add(o1);
        objets.add(o2);

        SacADos sac = new SacADos(budgets.length, budgets, objets);
        SacADos solution=solver.solve(sac);

        assertEquals(1, solution.getObjets().size());
        assertTrue(solution.getObjets().contains(o2));
        assertFalse(solution.getObjets().contains(o1));
    }

    /** Liste d’objets vide → solution vide */
    @Test
    public void listeObjetsVide() {
        int[] budgets = {10, 10, 10};
        List<Objet> objets = new ArrayList<>();

        SacADos sac = new SacADos(budgets.length, budgets, objets);
        SacADos solution=solver.solve(sac);

        assertTrue(solution.getObjets().isEmpty());
    }

    /** Budgets tous à zéro, coûts positifs → aucun objet */
    @Test
    public void budgetsTousZero() {
        int[] budgets = {0, 0, 0};

        Objet o1 = new Objet(5, new int[]{1, 0, 0});
        Objet o2 = new Objet(8, new int[]{0, 2, 1});

        List<Objet> objets = new ArrayList<>();
        objets.add(o1);
        objets.add(o2);

        SacADos sac = new SacADos(budgets.length, budgets, objets);
        SacADos solution=solver.solve(sac);

        assertTrue(solution.getObjets().isEmpty());
    }

    /** Objets à coûts nuls, même budgets = 0 → ils doivent tous être pris */
    @Test
    public void objetsCoutsNuls() {
        int[] budgets = {0, 0, 0};

        Objet o1 = new Objet(5,  new int[]{0, 0, 0});
        Objet o2 = new Objet(10, new int[]{0, 0, 0});

        List<Objet> objets = new ArrayList<>();
        objets.add(o1);
        objets.add(o2);

        SacADos sac = new SacADos(budgets.length, budgets, objets);
        SacADos solution=solver.solve(sac);

        assertEquals(2, solution.getObjets().size());
        assertTrue(solution.getObjets().contains(o1));
        assertTrue(solution.getObjets().contains(o2));
    }

    /** Budget environnemental limitant */
    @Test
    public void budgetEnvLimitant() {
        int[] budgets = {100, 5, 100};

        Objet o1 = new Objet(10, new int[]{1, 6, 1}); // env = 6 > 5
        Objet o2 = new Objet(8,  new int[]{1, 3, 1}); // env = 3 <= 5

        List<Objet> objets = new ArrayList<>();
        objets.add(o1);
        objets.add(o2);

        SacADos sac = new SacADos(budgets.length, budgets, objets);
        SacADos solution=solver.solve(sac);

        assertEquals(1, solution.getObjets().size());
        assertTrue(solution.getObjets().contains(o2));
        assertFalse(solution.getObjets().contains(o1));
    }

    /** Budget social limitant */
    @Test
    public void budgetSocLimitant() {
        int[] budgets = {100, 100, 5};

        Objet o1 = new Objet(10, new int[]{1, 1, 6}); // soc = 6 > 5
        Objet o2 = new Objet(8,  new int[]{1, 1, 3}); // soc = 3 <= 5

        List<Objet> objets = new ArrayList<>();
        objets.add(o1);
        objets.add(o2);

        SacADos sac = new SacADos(budgets.length, budgets, objets);
        SacADos solution=solver.solve(sac);

        assertEquals(1, solution.getObjets().size());
        assertTrue(solution.getObjets().contains(o2));
        assertFalse(solution.getObjets().contains(o1));
    }

    /** Cas spécial : retrait puis ré-ajout d’un objet via la phase d’ajout */
    @Test
    public void testReAjoutApresRetrait() {
        int[] budgets = {10, 10, 10};

        // voir analyse : on finit normalement avec o1 et o3
        Objet o1 = new Objet(10, new int[]{6, 0, 0}); // très intéressant
        Objet o2 = new Objet(9,  new int[]{6, 0, 0}); // intermédiaire
        Objet o3 = new Objet(4,  new int[]{4, 0, 0}); // moins intéressant mais pas trop cher

        List<Objet> objets = new ArrayList<>();
        objets.add(o1);
        objets.add(o2);
        objets.add(o3);

        SacADos sac = new SacADos(budgets.length, budgets, objets);
        SacADos solution=solver.solve(sac);

        // On s’attend à ce que o2 soit finalement exclu, et que o1 + o3 restent
        assertTrue(solution.getObjets().contains(o1));
        assertTrue(solution.getObjets().contains(o3));
        assertFalse(solution.getObjets().contains(o2));

        int[] total = {0, 0, 0};
        for (Objet o : solution.getObjets()) {
            total[0] += o.getCouts()[0];
            total[1] += o.getCouts()[1];
            total[2] += o.getCouts()[2];
        }
        assertTrue(total[0] <= budgets[0]);
    }

    /** Objet avec utilité nulle : il doit être sacrifié si on doit retirer quelqu’un */
    @Test
    public void testR15_objetUtiliteNulle() {
        int[] budgets = {5, 5, 5};

        Objet o1 = new Objet(0,  new int[]{3, 3, 3});  // utilité nulle
        Objet o2 = new Objet(10, new int[]{3, 3, 3});  // même coût, utilité > 0

        List<Objet> objets = new ArrayList<>();
        objets.add(o1);
        objets.add(o2);

        SacADos sac = new SacADos(budgets.length, budgets, objets);
        SacADos solution=solver.solve(sac);

        assertEquals(1, solution.getObjets().size());
        assertTrue(solution.getObjets().contains(o2));
        assertFalse(solution.getObjets().contains(o1));
    }
    
    /** Tous les objets dépassent individuellement un budget → solution vide */
    @Test
    public void testTousObjetsIndividuellementTropChers() {
        int[] budgets = {5, 5, 5};

        // Chaque objet dépasse au moins un des budgets
        Objet o1 = new Objet(10, new int[]{6, 1, 1}); // eco trop cher
        Objet o2 = new Objet(8,  new int[]{1, 6, 1}); // env trop cher
        Objet o3 = new Objet(7,  new int[]{1, 1, 6}); // soc trop cher

        List<Objet> objets = new ArrayList<>();
        objets.add(o1);
        objets.add(o2);
        objets.add(o3);

        SacADos sac = new SacADos(budgets.length, budgets, objets);
        SacADos solution=solver.solve(sac);

        assertTrue(solution.getObjets().isEmpty(),
                "Si chaque objet dépasse un budget, la solution doit être vide.");
    }

    /** Budgets très grands : on doit garder tous les objets (aucun retrait, aucun ajout) */
    @Test
    public void testBudgetsTresGrands_gardeTousLesObjets() {
        int[] budgets = {1_000, 1_000, 1_000};

        Objet o1 = new Objet(5,  new int[]{10, 20, 30});
        Objet o2 = new Objet(8,  new int[]{15, 10, 5});
        Objet o3 = new Objet(3,  new int[]{40, 10, 10});

        List<Objet> objets = new ArrayList<>();
        objets.add(o1);
        objets.add(o2);
        objets.add(o3);

        SacADos sac = new SacADos(budgets.length, budgets, objets);
        SacADos solution=solver.solve(sac);

        assertEquals(objets.size(), solution.getObjets().size(),
                "Avec des budgets énormes, tous les objets doivent être conservés.");
        assertTrue(solution.getObjets().containsAll(objets));
    }

    /** L’ordre initial de la liste ne doit pas changer la solution (même ensemble d’objets) */
    @Test
    public void testIndependanceOrdreListe() {
        int[] budgets = {10, 10, 10};

        Objet o1 = new Objet(9,  new int[]{3, 2, 1});
        Objet o2 = new Objet(7,  new int[]{2, 3, 2});
        Objet o3 = new Objet(5,  new int[]{4, 1, 1});

        // ordre 1
        List<Objet> objets1 = new ArrayList<>();
        objets1.add(o1);
        objets1.add(o2);
        objets1.add(o3);

        // ordre 2 (mêmes objets, ordre différent)
        List<Objet> objets2 = new ArrayList<>();
        objets2.add(o3);
        objets2.add(o1);
        objets2.add(o2);
        SacADos sac1 = new SacADos(budgets.length, budgets, objets1);
        SacADos sol1 = solver.solve(sac1);
        
        SacADos sac2 = new SacADos(budgets.length, budgets, objets2);  
        SacADos sol2 = solver.solve(sac2);

        // On compare les ensembles (pas l’ordre)
        assertEquals(sol1.getObjets().size(), sol2.getObjets().size(),
                "Changer l’ordre de la liste ne doit pas changer la taille de la solution.");
        assertTrue(sol1.getObjets().containsAll(sol2.getObjets()) && sol2.getObjets().containsAll(sol1.getObjets()),
                "Changer l’ordre de la liste ne doit pas changer l’ensemble des objets sélectionnés.");
    }
    
    @Test
    public void solve_4Objets_respecteBudgets_etGardeObjetsAttendus() {
        int[] budgets = {10, 10, 10};

        Objet o1 = new Objet(10, new int[]{5, 3, 2});
        Objet o4 = new Objet(8,  new int[]{4, 4, 4});
        Objet o3 = new Objet(5,  new int[]{3, 2, 1});
        Objet o2 = new Objet(12, new int[]{8, 7, 6});

        List<Objet> objets = new ArrayList<>();
        objets.add(o1);
        objets.add(o4);
        objets.add(o3);
        objets.add(o2);

        SacADos sac = new SacADos(budgets.length, budgets, objets);

        SacADos solution = solver.solve(sac);

        assertNotNull(solution, "La solution ne doit pas être null");

        // Vérifie les budgets
        int[] total = new int[budgets.length];
        for (Objet o : solution.getObjets()) {
            for (int d = 0; d < budgets.length; d++) {
                total[d] += o.getCouts()[d];
            }
        }
        for (int d = 0; d < budgets.length; d++) {
            assertTrue(total[d] <= budgets[d],
                    "Budget dépassé en dimension " + d + " : " + total[d] + " > " + budgets[d]);
        }

        // Vérifie les objets attendus (adapte si ton algo choisit autre chose)
        assertTrue(solution.getObjets().contains(o1), "o1 doit être dans la solution");
        assertTrue(solution.getObjets().contains(o4), "o2 doit être dans la solution");
    }

    @Test
    void solve_4Objets_dimension5_respecteBudgets() {

        int[] budgets = {10, 10, 10, 10, 10};

        Objet o1 = new Objet(20, new int[]{1, 2, 2, 2, 2});
        Objet o2 = new Objet(15, new int[]{5, 1, 2, 1, 2});
        Objet o3 = new Objet(12, new int[]{4, 3, 3, 2, 1});
        Objet o4 = new Objet(30, new int[]{9, 0, 0, 0,0 }); // trop cher

        List<Objet> objets = new ArrayList<>();
        objets.add(o1);
        objets.add(o2);
        objets.add(o3);
        objets.add(o4);

        SacADos sac = new SacADos(5, budgets, objets);

        SacADos solution = solver.solve(sac);

        assertNotNull(solution, "La solution ne doit pas être null");

        // Vérification des budgets (5 dimensions)
        int[] coutsTotaux = new int[5];

        for (Objet o : solution.getObjets()) {
            for (int d = 0; d < 5; d++) {
                coutsTotaux[d] += o.getCouts()[d];
            }
        }

        for (int d = 0; d < 5; d++) {
            assertTrue(
                coutsTotaux[d] <= budgets[d],
                "Budget dépassé en dimension " + d +
                " : " + coutsTotaux[d] + " > " + budgets[d]
            );
        }
        assertTrue(solution.getObjets().contains(o1), "o1 doit être dans la solution");
        assertTrue(solution.getObjets().contains(o4), "o2 doit être dans la solution");
    }

	
	
	// Test exception
	
	/**
     * Test basique : le solveur doit retourner une solution faisable (respect des budgets).
     */
    @Test
    public void testSolveRetraitFaisable() {

        int k = 3;
        int[] budgets = {10, 10, 10};

        List<Objet> objets = new ArrayList<>();
        objets.add(new Objet(10, new int[]{5, 5, 5}));
        objets.add(new Objet(8, new int[]{6, 6, 6}));
        objets.add(new Objet(6, new int[]{4, 4, 4}));

        SacADos sac = new SacADos(k, budgets, objets);

        GloutonAjoutSolver ajoutSolver =
                new GloutonAjoutSolver(new GloutonAjoutComparator(k));

        GloutonRetraitSolver retraitSolver =
                new GloutonRetraitSolver(ajoutSolver);

        SacADos solution = retraitSolver.solve(sac);

        assertNotNull(solution);
        assertTrue(solution.getObjets().size() > 0);

        // Vérification des budgets
        int[] somme = new int[k];
        for (Objet o : solution.getObjets()) {
            for (int i = 0; i < k; i++) {
                somme[i] += o.getCouts()[i];
            }
        }

        for (int i = 0; i < k; i++) {
            assertTrue(somme[i] <= budgets[i], "Budget dépassé sur la dimension " + i);
        }
    }

    /**
     * Test : si tous les objets respectent déjà les budgets, aucun retrait ne doit être nécessaire.
     */
    @Test
    public void testAucunRetraitNecessaire() {

        int k = 3;
        int[] budgets = {20, 20, 20};

        List<Objet> objets = new ArrayList<>();
        objets.add(new Objet(10, new int[]{3, 3, 3}));
        objets.add(new Objet(8, new int[]{4, 4, 4}));

        SacADos sac = new SacADos(k, budgets, objets);

        GloutonAjoutSolver ajoutSolver =
                new GloutonAjoutSolver(new GloutonAjoutComparator(k));

        GloutonRetraitSolver retraitSolver =
                new GloutonRetraitSolver(ajoutSolver);

        SacADos solution = retraitSolver.solve(sac);

        assertEquals(2, solution.getObjets().size());
    }

    /**
     * Test si le sac est null alors une exception est attendue
     */
    @Test
    public void testSolveSacNull() {

        GloutonAjoutSolver ajoutSolver =
                new GloutonAjoutSolver(new GloutonAjoutComparator(3));

        GloutonRetraitSolver retraitSolver =
                new GloutonRetraitSolver(ajoutSolver);

        assertThrows(IllegalArgumentException.class, () -> {retraitSolver.solve(null);});
    }

    /**
     * Test : solveur d’ajout null, exception au constructeur
     */
    @Test
    public void testConstructeurAjoutSolverNull() {

        assertThrows(IllegalArgumentException.class, () -> {new GloutonRetraitSolver(null);});
    }


}
