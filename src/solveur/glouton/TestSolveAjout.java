package solveur.glouton;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import solveur.glouton.*;
import sacADos.*;

import java.util.ArrayList;
import java.util.List;


public class TestSolveAjout {
	
	// A COMPLETER ET A REMETTRE EN FORME
	
	/* 
    TEST 1 : un seul objet qui rentre
*/
 @Test
 public void testUnObjetQuiRentre() {
     GloutonAjoutSolver solver =
             new GloutonAjoutSolver(new GloutonAjoutComparator(3));

     int[] budgets = {10, 10, 10};

     Objet o = new Objet(10, new int[]{3, 2, 1});
     List<Objet> objets = List.of(o);

     SacADos sac = new SacADos(3, budgets, objets);
     SacADos res = solver.solve(sac);

     assertEquals(1, res.getObjets().size());
     assertTrue(res.getObjets().contains(o));
 }

 /* 
    TEST 2 : objet dépasse budget éco
*/
 @Test
 public void testObjetDepasseBudgetEco() {
     GloutonAjoutSolver solver =
             new GloutonAjoutSolver(new GloutonAjoutComparator(3));

     int[] budgets = {5, 10, 10};

     Objet o = new Objet(10, new int[]{6, 2, 3});
     SacADos sac = new SacADos(3, budgets, List.of(o));

     SacADos res = solver.solve(sac);

     assertTrue(res.getObjets().isEmpty());
 }

 /* 
    TEST 5 : deux objets qui passent ensemble
*/
 @Test
 public void testDeuxObjetsQuiRentrentTousLesDeux() {
     GloutonAjoutSolver solver =
             new GloutonAjoutSolver(new GloutonAjoutComparator(3));

     int[] budgets = {10, 10, 10};

     Objet o1 = new Objet(10, new int[]{3, 2, 1});
     Objet o2 = new Objet(8, new int[]{2, 3, 1});

     SacADos sac = new SacADos(3, budgets, List.of(o1, o2));
     SacADos res = solver.solve(sac);

     assertEquals(2, res.getObjets().size());
     assertTrue(res.getObjets().contains(o1));
     assertTrue(res.getObjets().contains(o2));
 }

 /* 
    Test 6 : deux objets incompatibles ensemble
*/
 @Test
 public void testDeuxObjetsQuiNePassentPasEnsemble() {
     GloutonAjoutSolver solver =
             new GloutonAjoutSolver(new GloutonAjoutComparator(3));

     int[] budgets = {5, 5, 5};

     Objet o1 = new Objet(10, new int[]{2, 4, 1});
     Objet o2 = new Objet(8, new int[]{2, 2, 1});

     SacADos sac = new SacADos(3, budgets, List.of(o1, o2));
     SacADos res = solver.solve(sac);

     assertEquals(1, res.getObjets().size());
     assertTrue(res.getObjets().contains(o2)); // meilleur intérêt
 }

 /* 
    TEST 11 : ordre glouton selon l’intérêt
*/
 @Test
 public void testOrdreGloutonSuivantInteret() {
     GloutonAjoutSolver solver =
             new GloutonAjoutSolver(new GloutonAjoutComparator(3));

     int[] budgets = {100, 100, 100};

     Objet oA = new Objet(10, new int[]{2, 2, 2});
     Objet oB = new Objet(9, new int[]{3, 3, 3});
     Objet oC = new Objet(8, new int[]{1, 4, 1});

     SacADos sac = new SacADos(3, budgets, List.of(oB, oA, oC));
     SacADos res = solver.solve(sac);

     List<Objet> sol = res.getObjets();

     assertEquals(3, sol.size());
     assertEquals(oA, sol.get(0));
     assertEquals(oC, sol.get(1));
     assertEquals(oB, sol.get(2));
 }

 /* 
    TEST 12 : liste vide
*/
 @Test
 public void testListeObjetsVide() {
     GloutonAjoutSolver solver =
             new GloutonAjoutSolver(new GloutonAjoutComparator(3));

     SacADos sac = new SacADos(3, new int[]{10, 10, 10}, new ArrayList<>());
     SacADos res = solver.solve(sac);

     assertTrue(res.getObjets().isEmpty());
 }

 /* 
    TEST 13 : budgets tous zéro
*/
 @Test
 public void testBudgetsTousZero() {
     GloutonAjoutSolver solver =
             new GloutonAjoutSolver(new GloutonAjoutComparator(3));

     Objet o1 = new Objet(5, new int[]{1, 0, 0});
     Objet o2 = new Objet(8, new int[]{0, 2, 1});

     SacADos sac = new SacADos(3, new int[]{0, 0, 0}, List.of(o1, o2));
     SacADos res = solver.solve(sac);

     assertTrue(res.getObjets().isEmpty());
 }
	

	// Test exceptions 
	
	@Test
    public void testSolve_SacNull() {
        GloutonAjoutSolver solver = new GloutonAjoutSolver(new GloutonAjoutComparator(3));
        assertThrows(IllegalArgumentException.class, () -> solver.solve(null));
    }

    @Test

    public void testSolve_DimensionInvalide() {
        GloutonAjoutSolver solver = new GloutonAjoutSolver(new GloutonAjoutComparator(2));

        int[] budgets = {10, 10};
        List<Objet> objets = new ArrayList<>();

        // L'erreur arrive AU CONSTRUCTEUR du sac
        assertThrows(IllegalArgumentException.class, () -> {
            SacADos sac = new SacADos(0, budgets, objets);
            solver.solve(sac); // (ligne inutile, mais ok)
        });
    }


    @Test
    public void testSolve_BudgetsNull() {
        GloutonAjoutSolver solver = new GloutonAjoutSolver(new GloutonAjoutComparator(3));

        List<Objet> objets = new ArrayList<>();

        // L'erreur arrive AU CONSTRUCTEUR du sac (budgets null interdit)
        assertThrows(IllegalArgumentException.class, () -> {
            SacADos sac = new SacADos(3, null, objets);
            solver.solve(sac);
        });
    }


    @Test
    public void testSolve_BudgetsMauvaiseTaille() {
	    GloutonAjoutSolver solver = new GloutonAjoutSolver(new GloutonAjoutComparator(3));
	
	    int[] budgets = {10, 10}; // devrait être 3 si dimension=3
	    List<Objet> objets = new ArrayList<>();
	
	    // L'erreur arrive AU CONSTRUCTEUR du sac (taille budgets != dimension)
	    assertThrows(IllegalArgumentException.class, () -> {
	        SacADos sac = new SacADos(3, budgets, objets);
	        solver.solve(sac);
	    });
    }

    @Test
    public void testSolve_ListeObjetsNull() {
        GloutonAjoutSolver solver = new GloutonAjoutSolver(new GloutonAjoutComparator(3));
        int[] budgets = {10, 10, 10};

        // ⚠️ Avec ton SacADos actuel, si objets == null,
        // tu risques d'avoir un NullPointerException dans le constructeur
        // car tu fais "for (Objet o : objets)" sans tester objets==null avant.
        //
        // -> Soit tu veux IllegalArgumentException (recommandé) et tu ajoutes un check dans SacADos,
        // -> soit tu testes NullPointerException.

        assertThrows(NullPointerException.class, () -> {
            SacADos sac = new SacADos(3, budgets, null);
            solver.solve(sac);
        });
    }

    @Test
    public void testSolve_ObjetNullDansListe() {
        GloutonAjoutSolver solver = new GloutonAjoutSolver(new GloutonAjoutComparator(3));
        int[] budgets = {10, 10, 10};

        List<Objet> objets = new ArrayList<>();
        objets.add(null);

        // L'erreur arrive AU CONSTRUCTEUR (liste contient null)
        assertThrows(IllegalArgumentException.class, () -> {
            SacADos sac = new SacADos(3, budgets, objets);
            solver.solve(sac);
        });
    }


    @Test
    public void testSolve_CoutsIncompatibles() {
        GloutonAjoutSolver solver = new GloutonAjoutSolver(new GloutonAjoutComparator(3));
        int[] budgets = {10, 10, 10};

        List<Objet> objets = new ArrayList<>();
        objets.add(new Objet(5, new int[]{3, 3})); // dimension 2 au lieu de 3

        // L'erreur arrive AU CONSTRUCTEUR (coûts incompatibles)
        assertThrows(IllegalArgumentException.class, () -> {
            SacADos sac = new SacADos(3, budgets, objets);
            solver.solve(sac);
        });
    }
}
