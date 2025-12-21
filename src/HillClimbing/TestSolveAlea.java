package HillClimbing;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import sacADos.Objet;
import sacADos.SacADos;

/**
* @author Lydia Chloe Zein
**/

/**
 * Classe test de la méthode solveAlea
 */

public class TestSolveAlea {
   
   
// Méthodes (helpers) que l'on va utiliser ultérieurement dans nos tests
	
	/**
	 * Vérifie si un objet est contenu dans une liste
	 * @param O liste d'objets
	 * @param id identifiant objet
	 * @return vrai si l'objet avec l'identifiant id est dans liste d'objet O et false sinon
	 */
   private boolean listeContientId(List<Objet> O, int id) {
       for (Objet o : O) {
           if (o.getId() == id) return true;
       }
       return false;
   }
   
   /**
    * Vérifie que tous les objets de S appartiennent à O
    * @param S liste d'objet
    * @param O liste d'objet
    */
   private void assertSolutionIncluseDansO_parId(List<Objet> S, List<Objet> O) {
       for (Objet s : S) {
           boolean present = false;
           for (Objet o : O) {
               if (o.getId() == s.getId()) {
                   present = true;
                   break;
               }
           }
           assertTrue(present, "La solution contient un objet qui n'est pas dans O (id=" + s.getId() + ")");
       }
   }


   // Test d'exceptions
   
   /**
    * Cas où S est NULL
    */
   @Test
   public void testSolveAlea_Exception_S_Null() {
       HillClimbingS solver = new HillClimbingS();
       List<Objet> O = new ArrayList<>();
       int[] budgets = new int[] {10, 10, 10};

       assertThrows(IllegalArgumentException.class, () -> solver.solveAlea(null, O, budgets));
   }
   
   /**
    * Cas où O est NULL
    */
   @Test
   public void testSolveAlea_Exception_O_Null() {
       HillClimbingS solver = new HillClimbingS();
       List<Objet> S = new ArrayList<>();
       int[] budgets = new int[] {10, 10, 10};

       assertThrows(IllegalArgumentException.class, () -> solver.solveAlea(S, null, budgets));
   }
   
   /**
    * Cas où la liste de budgets est NULL
    */
   @Test
   public void testSolveAlea_Exception_Budgets_Null() {
       HillClimbingS solver = new HillClimbingS();
       List<Objet> S = new ArrayList<>();
       List<Objet> O = new ArrayList<>();

       assertThrows(IllegalArgumentException.class, () -> solver.solveAlea(S, O, null));
   }
   
   /**
    * Cas où la liste de budgets est vide
    */
   @Test
   public void testSolveAlea_Exception_Budgets_Vide() {
       HillClimbingS solver = new HillClimbingS();
       List<Objet> S = new ArrayList<>();
       List<Objet> O = new ArrayList<>();
       int[] budgets = new int[] {}; // vide

       assertThrows(IllegalArgumentException.class, () -> solver.solveAlea(S, O, budgets));
   }
   
	/**
	 * Cas où il y a un ou des budgets négatifs dans liste de budgets
	 */
   @Test
   public void testSolveAlea_Exception_Budget_Negatif() {
       HillClimbingS solver = new HillClimbingS();
       List<Objet> S = new ArrayList<>();
       List<Objet> O = new ArrayList<>();
       int[] budgets = new int[] {10, -1, 10};

       assertThrows(IllegalArgumentException.class, () -> solver.solveAlea(S, O, budgets));
   }

   /**
    * Cas où S contient au moins un objet NULL
    */
   @Test
   public void testSolveAlea_Exception_S_ContientNull() {
       HillClimbingS solver = new HillClimbingS();

       List<Objet> S = new ArrayList<>();
       S.add(null);

       List<Objet> O = new ArrayList<>();
       int[] budgets = new int[] {10, 10, 10};

       assertThrows(IllegalArgumentException.class, () -> solver.solveAlea(S, O, budgets));
   }

   /**
    * Cas où O contient au moins un objet NULL
    */
   @Test
   public void testSolveAlea_Exception_O_ContientNull() {
       HillClimbingS solver = new HillClimbingS();

       List<Objet> S = new ArrayList<>();
       List<Objet> O = new ArrayList<>();
       O.add(null);

       int[] budgets = new int[] {10, 10, 10};

       assertThrows(IllegalArgumentException.class, () -> solver.solveAlea(S, O, budgets));
   }
   
   /**
    * Cas où S n'est pas un sous-ensemble de O
    */
   @Test
   public void testSolveAlea_Exception_S_PasSousEnsembleDeO() {
       HillClimbingS solver = new HillClimbingS();

       Objet s1 = new Objet(5, new int[]{1, 1, 1});

       List<Objet> S = new ArrayList<>();
       S.add(s1);

       List<Objet> O = new ArrayList<>(); // n'inclut pas s1
       int[] budgets = new int[] {100, 100, 100};

       assertThrows(IllegalArgumentException.class, () -> solver.solveAlea(S, O, budgets));
   }

   
   // Test de comportement et cohérence avec la classe SacADos

   	/**
   	 * Vérification du budget et de la dimension de ce dernier dans la solution renvoyée 
   	 */
   @Test
   public void testSolveAlea_RetourneSacAvecMemeBudgetsEtDimension() {
       HillClimbingS solver = new HillClimbingS();

       Objet o1 = new Objet(5, new int[]{1, 1, 1});

       List<Objet> O = new ArrayList<>();
       O.add(o1);

       List<Objet> S = new ArrayList<>();
       S.add(o1);

       int[] budgets = new int[]{10, 10, 10};

       SacADos res = solver.solveAlea(S, O, budgets);

       assertNotNull(res);
       assertEquals(3, res.getDimension(), "La dimension doit être budgets.length");
       assertArrayEquals(budgets, res.getBudgets(), "Budgets du sac doivent être ceux passés en paramètre");
   }

   
   /**
    * Vérifie que la solution finale respecte toutes les contraintes de budget
    */
   @Test
   public void testSolveAlea_SolutionFinaleRecevableSelonVoisin() {
       HillClimbingS solver = new HillClimbingS();

       Objet o1 = new Objet(5, new int[]{2, 2, 2});
       Objet o2 = new Objet(6, new int[]{1, 1, 1});

       List<Objet> O = new ArrayList<>();
       O.add(o1);
       O.add(o2);

       List<Objet> S = new ArrayList<>();
       S.add(o1);

       int[] budgets = new int[]{10, 10, 10};

       SacADos res = solver.solveAlea(S, O, budgets);

       Voisin vFinal = new Voisin(res.getObjets());
       assertTrue(vFinal.estRecevable(budgets), "La solution retournée doit respecter les budgets");
   }
   
   /**
    * Vérifie que la solution finale est bien inluse dans O
    */
   @Test
   public void testSolveAlea_SolutionFinaleIncluseDansO() {
       HillClimbingS solver = new HillClimbingS();

       Objet o1 = new Objet(5, new int[]{1, 1, 1});
       Objet o2 = new Objet(6, new int[]{1, 1, 1});
       Objet o3 = new Objet(7, new int[]{1, 1, 1});

       List<Objet> O = new ArrayList<>();
       O.add(o1);
       O.add(o2);
       O.add(o3);

       List<Objet> S = new ArrayList<>();
       S.add(o1);

       int[] budgets = new int[]{100, 100, 100};

       SacADos res = solver.solveAlea(S, O, budgets);

       assertSolutionIncluseDansO_parId(res.getObjets(), O);
   }


   
   // Tests des cas limites

   	/**
   	 * Cas où S est vide
   	 */
   @Test
   public void testSolveAlea_SVide_RetourneSolutionVide() {
       HillClimbingS solver = new HillClimbingS();

       List<Objet> S = new ArrayList<>(); // vide

       // O peut contenir des objets, mais comme S est vide, aucun voisin n'est générable
       Objet o1 = new Objet(10, new int[]{1, 1, 1});
       List<Objet> O = new ArrayList<>();
       O.add(o1);

       int[] budgets = new int[]{10, 10, 10};

       SacADos res = solver.solveAlea(S, O, budgets);

       assertNotNull(res);
       assertEquals(0, res.getObjets().size(), "Si S est vide, la solution reste vide");
       assertTrue(new Voisin(res.getObjets()).estRecevable(budgets));
   }

   	/**
   	 * Cas où O est égale à S
   	 */
   @Test
   public void testSolveAlea_OEgaleS_DoncAPasDeVoisins_RetourneS() {
       HillClimbingS solver = new HillClimbingS();

       Objet o1 = new Objet(10, new int[]{1, 1, 1});
       Objet o2 = new Objet(20, new int[]{1, 1, 1});

       List<Objet> S = new ArrayList<>();
       S.add(o1);
       S.add(o2);

       List<Objet> O = new ArrayList<>();
       O.add(o1);
       O.add(o2); // O == S => A est vide

       int[] budgets = new int[]{100, 100, 100};

       SacADos res = solver.solveAlea(S, O, budgets);

       // pas de voisins => listeVoisins vide => break => solution = S
       assertEquals(2, res.getObjets().size());
       assertTrue(res.getObjets().contains(o1));
       assertTrue(res.getObjets().contains(o2));
   }
   
   /**
    * Vérification de l'amélioration de la solution lorsque cela est possible
    * 
    * O = {oFaible, oFort}
    * S = {oFaible}
    * Les budgets sont larges donc tous les voisins sont recevables.
    *
    * Même si on mélange S' et A, la seule solution voisine possible consiste à remplacer oFaible par oFort.
    *
    * On s'attend à ce que solveAlea renvoie un sac contenant oFort.
    */
   
   @Test
   public void testSolveAlea1_AmelioreSolutionQuandPossible() {

       // Objet d'utilité la plus faible
       Objet oFaible = new Objet(5, new int[]{1, 1, 1});
       // Objet d'utilité la plus forte
       Objet oFort   = new Objet(10, new int[]{1, 1, 1});

       // Ensemble total O
       List<Objet> O = new ArrayList<>();
       O.add(oFaible);
       O.add(oFort);

       // Solution initiale S : on part seulement avec oFaible
       List<Objet> S = new ArrayList<>();
       S.add(oFaible);

       // Budgets très larges
       int[] budgets = new int[]{100, 100, 100};

       HillClimbingS solver = new HillClimbingS();

       SacADos resultat = solver.solveAlea(S, O, budgets);

       List<Objet> objetsSolution = resultat.getObjets();

       // Comme S ne contient qu'un seul objet, même mélangé, la seule amélioration possible est de remplacer oFaible par oFort.
       assertEquals(1, objetsSolution.size(), "La solution finale devrait contenir exactement 1 objet.");
       assertTrue(objetsSolution.contains(oFort), "La solution finale devrait contenir l'objet de plus grande utilité.");
       assertFalse(objetsSolution.contains(oFaible), "La solution finale ne devrait plus contenir l'objet de faible utilité.");
   }

   /**
    * Vérification que la solution ne change pas lorsqu'elle est déjà optimale
    * 
    * O = {oFort, oFaible}
    * S = {oFort}
    *
    * La solution initiale est déjà meilleure que tous ses voisins.
    * Même avec mélange aléatoire, solveAlea ne doit pas détériorer la solution.
    */
   @Test
   public void testSolveAlea2_GardeSolutionSiDejaOptimale() {

       Objet oFort   = new Objet(10, new int[]{1, 1, 1});
       Objet oFaible = new Objet(5,  new int[]{1, 1, 1});

       // Ensemble total
       List<Objet> O = new ArrayList<>();
       O.add(oFort);
       O.add(oFaible);

       // Solution initiale déjà optimale localement
       List<Objet> S = new ArrayList<>();
       S.add(oFort);

       int[] budgets = new int[]{100, 100, 100};

       HillClimbingS solver = new HillClimbingS();

       SacADos resultat = solver.solveAlea(S, O, budgets);

       List<Objet> objetsSolution = resultat.getObjets();

       assertEquals(1, objetsSolution.size(), "La solution finale doit contenir 1 objet.");
       assertTrue(objetsSolution.contains(oFort), "La solution finale doit toujours contenir l'objet de forte utilité.");
       assertFalse(objetsSolution.contains(oFaible), "La solution finale ne doit pas contenir un voisin moins bon.");
   }

   /**
    * On vérifie que la solution respecte les budgets
    * un objet trop coûteux ne doit jamais apparaître dans la solution finale.
    */
   
   @Test
   public void testSolveAlea_3RespecteTousLesBudgets() {

       // Objet peu coûteux
       Objet oPeuCouteux = new Objet(5, new int[]{1, 1, 1});
       // Objet trop coûteux pour le budget
       Objet oTropCher = new Objet(100, new int[]{10, 10, 10});

       List<Objet> O = new ArrayList<>();
       O.add(oPeuCouteux);
       O.add(oTropCher);

       // Solution initiale : sac avec l'objet peu coûteux
       List<Objet> S = new ArrayList<>();
       S.add(oPeuCouteux);

       // Budgets insuffisants pour accepter oTropCher
       int[] budgets = new int[]{3, 3, 3};

       HillClimbingS solver = new HillClimbingS();

       SacADos resultat = solver.solveAlea(S, O, budgets);

       List<Objet> objetsSolution = resultat.getObjets();

       assertTrue(objetsSolution.contains(oPeuCouteux),"La solution doit contenir l'objet qui respecte les budgets.");
       assertFalse(objetsSolution.contains(oTropCher), "La solution ne doit pas contenir l'objet trop coûteux.");
   }
   

  // Test avec plusieurs voisins

   	/**
   	 * Vérification de l'optimalité de la solution avec plusieurs voisins
   	 */
   @Test
   public void testSolveAlea_ChoisitLeMeilleurVoisinParmiPlusieurs() {
       HillClimbingS solver = new HillClimbingS();

       // S.size=2, A.size=2 => 4 voisins maximum, donc même avec shuffle, on peut tous les tester
       Objet s1 = new Objet(1, new int[]{1, 1, 1});
       Objet s2 = new Objet(1, new int[]{1, 1, 1});

       Objet aFort = new Objet(100, new int[]{1, 1, 1});
       Objet aMoyen = new Objet(10, new int[]{1, 1, 1});

       List<Objet> S = new ArrayList<>();
       S.add(s1);
       S.add(s2);

       List<Objet> O = new ArrayList<>();
       O.add(s1);
       O.add(s2);
       O.add(aFort);
       O.add(aMoyen);

       int[] budgets = new int[]{100, 100, 100};

       SacADos res = solver.solveAlea(S, O, budgets);

       // On vérifie au moins une propriété : l'objectif final >= objectif initial
       int objInit = new Voisin(S).ObjectifVoisin();
       int objFinal = new Voisin(res.getObjets()).ObjectifVoisin();

       assertTrue(objFinal >= objInit, "La solution finale ne doit pas être pire que la solution initiale");
       assertTrue(res.getObjets().contains(aFort), "On s'attend à voir l'objet le plus utile choisi");
   }
   
   /**
    * Cas où l'on trouve un voisin avec le même objectif 
    */
   @Test
   public void testSolveAlea_EgaliteObjectif_PeutChangerMaisNeDoitPasDetruireRecevabilite() {
       HillClimbingS solver = new HillClimbingS();

       // Remplacement donne la même utilité => la méthode accepte >= donc elle peut changer
       Objet s1 = new Objet(10, new int[]{1, 1, 1});
       Objet a1 = new Objet(10, new int[]{1, 1, 1}); // même utilité

       List<Objet> S = new ArrayList<>();
       S.add(s1);

       List<Objet> O = new ArrayList<>();
       O.add(s1);
       O.add(a1);

       int[] budgets = new int[]{10, 10, 10};

       SacADos res = solver.solveAlea(S, O, budgets);

       // Le résultat peut contenir s1 ou a1, mais doit rester recevable et cohérent
       assertEquals(1, res.getObjets().size());
       assertTrue(res.getObjets().contains(s1) || res.getObjets().contains(a1));
       assertTrue(new Voisin(res.getObjets()).estRecevable(budgets));
       assertSolutionIncluseDansO_parId(res.getObjets(), O);
   }
   
   /**
    * Cas avec plusieurs voisins
    */
   @Test
   public void testSolveAlea_GrandNombreDeVoisins_ObjectifNeDiminueJamais() {

       HillClimbingS solver = new HillClimbingS();

       // Beaucoup de voisins : S contient 6 objets et A aussi => 36 voisins possibles
       int[] budgets = new int[] { 100, 100, 100 };

       List<Objet> S = new ArrayList<>();
       for (int i = 0; i < 6; i++) {
           S.add(new Objet(1, new int[]{1, 1, 1})); // faible utilité
       }

       List<Objet> A = new ArrayList<>();
       for (int i = 0; i < 6; i++) {
           A.add(new Objet(100, new int[]{1, 1, 1})); // forte utilité
       }

       List<Objet> O = new ArrayList<>();
       O.addAll(S);
       O.addAll(A);

       int objInitial = new Voisin(S).ObjectifVoisin();

       SacADos res = solver.solveAlea(S, O, budgets);

       int objFinal = new Voisin(res.getObjets()).ObjectifVoisin();

       // L'algorithme fait des améliorations si meilleurObjectif >= objectifSolution
       // Donc l'objectif final ne doit pas être inférieur à l'objectif initial
       assertTrue(objFinal >= objInitial, "Avec beaucoup de voisins, l'objectif ne doit jamais diminuer");

       // On vérifie que la nouvelle solution est toujours recevable
       assertTrue(new Voisin(res.getObjets()).estRecevable(budgets));
       assertSolutionIncluseDansO_parId(res.getObjets(), O);
   }
   
  // Test avec budget de dimension 2

   	/**
   	 * Vérification avec budget de dimension 2
   	 */
   @Test
   public void testSolveAlea_BudgetsDimension2_Fonctionne() {
       HillClimbingS solver = new HillClimbingS();

       Objet o1 = new Objet(5, new int[]{2, 2});
       Objet o2 = new Objet(10, new int[]{2, 2});

       List<Objet> S = new ArrayList<>();
       S.add(o1);

       List<Objet> O = new ArrayList<>();
       O.add(o1);
       O.add(o2);

       int[] budgets = new int[]{10, 10}; // 2 dimensions seulement

       SacADos res = solver.solveAlea(S, O, budgets);

       assertEquals(2, res.getDimension());
       assertArrayEquals(budgets, res.getBudgets());
       assertTrue(new Voisin(res.getObjets()).estRecevable(budgets));
       assertSolutionIncluseDansO_parId(res.getObjets(), O);
   }
   
   


}
