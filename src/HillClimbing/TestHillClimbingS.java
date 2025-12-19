package HillClimbing;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import HillClimbing.*; // vérifier si nécessaire


import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

import sacADos.Objet;
import sacADos.SacADos;

public class TestHillClimbingS {
	
	// Test Difference
	
	/**
     * Cas 1 : O contient {o1, o2, o3}, S contient {o1, o3}
     * → Difference(O, S) doit renvoyer {o2}.
     */
    
    @Test
    public void testDifference_CasNormal() {
        // Création des objets
        Objet o1 = new Objet(10, new int[]{1, 2, 3});
        Objet o2 = new Objet(5,  new int[]{0, 1, 0});
        Objet o3 = new Objet(7,  new int[]{2, 2, 1});

        // Liste O = {o1, o2, o3}
        List<Objet> O = new ArrayList<>();
        O.add(o1);
        O.add(o2);
        O.add(o3);

        // Liste S = {o1, o3}
        List<Objet> S = new ArrayList<>();
        S.add(o1);
        S.add(o3);

        HillClimbingS solver = new HillClimbingS();

        List<Objet> resultat = solver.Difference(O, S);

        // On s'attend à avoir uniquement o2 dans le résultat
        assertEquals(1, resultat.size(), "La liste résultat doit contenir exactement 1 objet.");
        assertTrue(resultat.contains(o2), "La liste résultat doit contenir o2.");
        assertFalse(resultat.contains(o1), "La liste résultat ne doit pas contenir o1.");
        assertFalse(resultat.contains(o3), "La liste résultat ne doit pas contenir o3.");
    }
    
    /**
     * Cas 2 : S est vide
     * → Difference(O, S) doit renvoyer tous les éléments de O.
     */
    @Test
    public void testDifference_SVide() {
        Objet o1 = new Objet(10, new int[]{1, 2, 3});
        Objet o2 = new Objet(5,  new int[]{0, 1, 0});

        List<Objet> O = new ArrayList<>();
        O.add(o1);
        O.add(o2);

        List<Objet> S = new ArrayList<>(); // vide

        HillClimbingS solver = new HillClimbingS();

        List<Objet> resultat = solver.Difference(O, S);

        assertEquals(2, resultat.size(), "La liste résultat doit contenir tous les objets de O.");
        assertTrue(resultat.contains(o1), "La liste résultat doit contenir o1.");
        assertTrue(resultat.contains(o2), "La liste résultat doit contenir o2.");
    }
    
    
    /**
     * Cas 3 : O est vide
     * → Difference(O, S) doit renvoyer une liste vide.
     */
    
    @Test
    public void testDifference_OVide() {
        List<Objet> O = new ArrayList<>(); // vide

        Objet o1 = new Objet(10, new int[]{1, 2, 3});
        List<Objet> S = new ArrayList<>();
        S.add(o1);

        HillClimbingS solver = new HillClimbingS();

        List<Objet> resultat = solver.Difference(O, S);

        assertTrue(resultat.isEmpty(), "La liste résultat doit être vide quand O est vide.");
    }
    
    /**
     * Cas 4 : S contient des objets qui ne sont pas dans O.
     * → Ils ne doivent pas influencer le résultat : on renvoie quand même tous les éléments de O
     *     qui ne sont pas dans S (ici tous, car aucun id en commun).
     */
    
    
    @Test
    public void testDifference_ObjetsDeSNonDansO() {
        Objet o1 = new Objet(10, new int[]{1, 2, 3});
        Objet o2 = new Objet(5,  new int[]{0, 1, 0});

        List<Objet> O = new ArrayList<>();
        O.add(o1);
        O.add(o2);

        // On crée un objet qui n'est pas dans O
        Objet o3 = new Objet(7, new int[]{2, 2, 1});

        List<Objet> S = new ArrayList<>();
        S.add(o3); // o3 n'est pas dans O

        HillClimbingS solver = new HillClimbingS();

        List<Objet> resultat = solver.Difference(O, S);

        // Comme aucun objet de O n'a le même id que ceux de S, le résultat doit être O
        assertEquals(2, resultat.size(), "La liste résultat doit contenir tous les objets de O.");
        assertTrue(resultat.contains(o1), "La liste résultat doit contenir o1.");
        assertTrue(resultat.contains(o2), "La liste résultat doit contenir o2.");
    }
    
    // test CreationListeVoisins
    
    /**
     * Cas 1 : nbVoisins > 0, on vérifie qu'on génère bien au plus nbVoisins voisins
     * et qu'ils correspondent à ce que fait la double boucle (i,j).
     */
    
    @Test
    public void testCreationListeVoisins_LimiteNombreVoisins() {
        // Objets de la solution S
        Objet s1 = new Objet(10, new int[]{1, 1, 1});
        Objet s2 = new Objet(20, new int[]{1, 1, 1});

        List<Objet> S = new ArrayList<>();
        S.add(s1);
        S.add(s2);

        // Objets de A (candidats pour remplacer ceux de S)
        Objet a1 = new Objet(30, new int[]{1, 1, 1});
        Objet a2 = new Objet(40, new int[]{1, 1, 1});

        List<Objet> A = new ArrayList<>();
        A.add(a1);
        A.add(a2);

        // Budgets très grands pour que tous les voisins soient recevables
        int[] budgets = new int[]{100, 100, 100};

        HillClimbingS solver = new HillClimbingS();

        int nbVoisins = 2;
        List<Voisin> voisins = solver.CreationListeVoisins(S, A, nbVoisins, budgets);

        // On doit avoir au plus nbVoisins voisins
        assertEquals(2, voisins.size(), "On doit générer exactement nbVoisins voisins recevables.");

        // La double boucle parcourt (i,j) = (0,0), (0,1), (1,0), (1,1)...
        // Avec nbVoisins = 2, on garde les deux premiers voisins :
        // i = 0, j = 0 -> [a1, s2]
        // i = 0, j = 1 -> [a2, s2]

        List<Objet> v0 = voisins.get(0).getVoisin();
        List<Objet> v1 = voisins.get(1).getVoisin();

        assertEquals(a1, v0.get(0));
        assertEquals(s2, v0.get(1));

        assertEquals(a2, v1.get(0));
        assertEquals(s2, v1.get(1));
    }

    /**
     * Cas 2 : nbVoisins == -1, on génère tous les voisins recevables possibles.
     * Pour S = {s1, s2} et A = {a1, a2}, et budgets grands, on doit obtenir 4 voisins :
     * [a1, s2], [a2, s2], [s1, a1], [s1, a2]
     */
    
    @Test
    public void testCreationListeVoisins_TousLesVoisins() {
        Objet s1 = new Objet(10, new int[]{1, 1, 1});
        Objet s2 = new Objet(20, new int[]{1, 1, 1});

        List<Objet> S = new ArrayList<>();
        S.add(s1);
        S.add(s2);

        Objet a1 = new Objet(30, new int[]{1, 1, 1});
        Objet a2 = new Objet(40, new int[]{1, 1, 1});

        List<Objet> A = new ArrayList<>();
        A.add(a1);
        A.add(a2);

        int[] budgets = new int[]{100, 100, 100};

        HillClimbingS solver = new HillClimbingS();

        List<Voisin> voisins = solver.CreationListeVoisins(S, A, -1, budgets);

        // i = 0, j = 0 -> [a1, s2]
        // i = 0, j = 1 -> [a2, s2]
        // i = 1, j = 0 -> [s1, a1]
        // i = 1, j = 1 -> [s1, a2]
        assertEquals(4, voisins.size(), "On doit générer tous les voisins possibles (4 ici).");

        // On va vérifier que ces 4 solutions existent bien
        boolean v_a1_s2 = false;
        boolean v_a2_s2 = false;
        boolean v_s1_a1 = false;
        boolean v_s1_a2 = false;

        for (Voisin v : voisins) {
            List<Objet> sol = v.getVoisin();
            if (sol.get(0) == a1 && sol.get(1) == s2) v_a1_s2 = true;
            if (sol.get(0) == a2 && sol.get(1) == s2) v_a2_s2 = true;
            if (sol.get(0) == s1 && sol.get(1) == a1) v_s1_a1 = true;
            if (sol.get(0) == s1 && sol.get(1) == a2) v_s1_a2 = true;
        }

        assertTrue(v_a1_s2, "Le voisin [a1, s2] doit être présent.");
        assertTrue(v_a2_s2, "Le voisin [a2, s2] doit être présent.");
        assertTrue(v_s1_a1, "Le voisin [s1, a1] doit être présent.");
        assertTrue(v_s1_a2, "Le voisin [s1, a2] doit être présent.");
    }

    /**
     * Cas 3 : nbVoisins = 0 → on ne génère aucun voisin.
     */
    
    @Test
    public void testCreationListeVoisins_NbVoisinsZero() {
        Objet s1 = new Objet(10, new int[]{1, 1, 1});
        Objet s2 = new Objet(20, new int[]{1, 1, 1});

        List<Objet> S = new ArrayList<>();
        S.add(s1);
        S.add(s2);

        Objet a1 = new Objet(30, new int[]{1, 1, 1});

        List<Objet> A = new ArrayList<>();
        A.add(a1);

        int[] budgets = new int[]{100, 100, 100};

        HillClimbingS solver = new HillClimbingS();

        List<Voisin> voisins = solver.CreationListeVoisins(S, A, 0, budgets);

        assertTrue(voisins.isEmpty(), "Aucun voisin ne doit être généré si nbVoisins = 0.");
    }

    /**
     * Cas 4 : aucun voisin recevable à cause des budgets trop faibles.
     * Tous les voisins générés violent les contraintes → liste vide.
     */
    
    @Test
    public void testCreationListeVoisins_AucunVoisinRecevable() {
        Objet s1 = new Objet(10, new int[]{5, 5, 5});
        Objet s2 = new Objet(20, new int[]{5, 5, 5});

        List<Objet> S = new ArrayList<>();
        S.add(s1);
        S.add(s2);

        Objet a1 = new Objet(30, new int[]{5, 5, 5});
        Objet a2 = new Objet(40, new int[]{10, 10, 10});

        List<Objet> A = new ArrayList<>();
        A.add(a1);
        A.add(a2);

        // Budgets trop petits pour accepter n'importe quel voisin
        int[] budgets = new int[]{1, 1, 1};

        HillClimbingS solver = new HillClimbingS();

        List<Voisin> voisins = solver.CreationListeVoisins(S, A, -1, budgets);

        assertTrue(voisins.isEmpty(),
                "Aucun voisin ne devrait être recevable avec des budgets si faibles.");
    }
    
    // test solve
    
    /**
     * Cas 1 :
     * O = {oFaible, oFort}
     * S = {oFaible}
     * Budgets larges, tous les voisins sont recevables.
     *
     * On s'attend à ce que solve remplace oFaible par oFort
     * et renvoie un sac contenant uniquement oFort.
     */
    
    @Test
    public void testSolve_AmelioreSolutionQuandPossible() {

        // Objet de faible utilité
        Objet oFaible = new Objet(5, new int[]{1, 1, 1});
        // Objet de forte utilité
        Objet oFort   = new Objet(10, new int[]{1, 1, 1});

        // Ensemble total O
        List<Objet> O = new ArrayList<>();
        O.add(oFaible);
        O.add(oFort);

        // Solution initiale S : on part seulement avec oFaible
        List<Objet> S = new ArrayList<>();
        S.add(oFaible);

        // Budgets très larges pour que tout soit recevable
        int[] budgets = new int[]{100, 100, 100};

        HillClimbingS solver = new HillClimbingS();

        SacADos resultat = solver.solve(S, O, budgets);

        List<Objet> objetsSolution = resultat.getObjets();

        // On s'attend à un sac avec un seul objet : oFort
        assertEquals(1, objetsSolution.size(), "La solution devrait contenir 1 objet.");
        assertTrue(objetsSolution.contains(oFort),
                "La solution finale devrait contenir l'objet de plus grande utilité.");
        assertFalse(objetsSolution.contains(oFaible),
                "La solution finale ne devrait plus contenir l'objet de faible utilité.");
    }

    /**
     * Cas 2 :
     * O = {oFort, oFaible}
     * S = {oFort}
     *
     * La solution initiale est déjà meilleure que tous ses voisins.
     * On s'attend à ce que solve garde la même solution.
     */
    
    @Test
    public void testSolve_GardeSolutionSiDejaOptimaleLocalement() {

        Objet oFort   = new Objet(10, new int[]{1, 1, 1});
        Objet oFaible = new Objet(5,  new int[]{1, 1, 1});

        List<Objet> O = new ArrayList<>();
        O.add(oFort);
        O.add(oFaible);

        // Solution initiale déjà "meilleure"
        List<Objet> S = new ArrayList<>();
        S.add(oFort);

        int[] budgets = new int[]{100, 100, 100};

        HillClimbingS solver = new HillClimbingS();

        SacADos resultat = solver.solve(S, O, budgets);

        List<Objet> objetsSolution = resultat.getObjets();

        assertEquals(1, objetsSolution.size(),
                "La solution devrait contenir 1 objet.");
        assertTrue(objetsSolution.contains(oFort),
                "La solution finale doit toujours contenir l'objet de forte utilité.");
        assertFalse(objetsSolution.contains(oFaible),
                "La solution finale ne doit pas remplacer oFort par un objet moins bon.");
    }

    /**
     * Cas 3 :
     * On vérifie que solve ne renvoie pas une solution qui dépasse les budgets.
     *
     * On met un objet très couteux dans O, mais avec un budget trop faible
     * pour l'accepter : il ne doit jamais apparaître dans la solution finale.
     */
    
    @Test
    public void testSolve_RespecteLesBudgets() {

        // Objet initial peu coûteux
        Objet oOk = new Objet(5, new int[]{1, 1, 1});
        // Objet trop coûteux pour le budget
        Objet oTropCher = new Objet(100, new int[]{10, 10, 10});

        List<Objet> O = new ArrayList<>();
        O.add(oOk);
        O.add(oTropCher);

        List<Objet> S = new ArrayList<>();
        S.add(oOk);

        // Budgets très faibles : le voisin avec oTropCher ne devrait pas être recevable
        int[] budgets = new int[]{3, 3, 3};

        HillClimbingS solver = new HillClimbingS();

        SacADos resultat = solver.solve(S, O, budgets);

        List<Objet> objetsSolution = resultat.getObjets();

        // La solution ne doit contenir que l'objet peu coûteux
        assertTrue(objetsSolution.contains(oOk),
                "La solution doit contenir l'objet qui respecte les budgets.");
        assertFalse(objetsSolution.contains(oTropCher),
                "La solution ne doit pas contenir l'objet qui viole les budgets.");
    }
    
    // Test solveAlea
    
    /**
    * Cas 1 :
    * O = {oFaible, oFort}
    * S = {oFaible}
    * Budgets larges -> tous les voisins sont recevables.
    *
    * Même si on mélange S' et A, la seule solution voisine possible
    * consiste à remplacer oFaible par oFort.
    *
    * On s'attend à ce que solveAlea renvoie un sac contenant oFort.
    */
   
   @Test
   public void testSolveAlea_AmelioreSolutionQuandPossible() {

       // Objet de faible utilité
       Objet oFaible = new Objet(5, new int[]{1, 1, 1});
       // Objet de forte utilité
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

       // Comme S ne contient qu'un seul objet, même mélangé, la seule amélioration possible
       // est de remplacer oFaible par oFort.
       assertEquals(1, objetsSolution.size(),
               "La solution finale devrait contenir exactement 1 objet.");
       assertTrue(objetsSolution.contains(oFort),
               "La solution finale devrait contenir l'objet de plus grande utilité.");
       assertFalse(objetsSolution.contains(oFaible),
               "La solution finale ne devrait plus contenir l'objet de faible utilité.");
   }

   /**
    * Cas 2 :
    * O = {oFort, oFaible}
    * S = {oFort}
    *
    * La solution initiale est déjà meilleure que tous ses voisins.
    * Même avec mélange aléatoire, solveAlea ne doit pas détériorer la solution.
    */
   @Test
   public void testSolveAlea_GardeSolutionSiDejaOptimaleLocalement() {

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

       assertEquals(1, objetsSolution.size(),
               "La solution finale doit contenir 1 objet.");
       assertTrue(objetsSolution.contains(oFort),
               "La solution finale doit toujours contenir l'objet de forte utilité.");
       assertFalse(objetsSolution.contains(oFaible),
               "La solution finale ne doit pas contenir un voisin moins bon.");
   }

   /**
    * Cas 3 :
    * On vérifie que solveAlea respecte les budgets :
    * un objet trop coûteux ne doit jamais apparaître dans la solution finale.
    */
   
   @Test
   public void testSolveAlea_RespecteLesBudgets() {

       // Objet peu coûteux
       Objet oOk = new Objet(5, new int[]{1, 1, 1});
       // Objet trop coûteux pour le budget
       Objet oTropCher = new Objet(100, new int[]{10, 10, 10});

       List<Objet> O = new ArrayList<>();
       O.add(oOk);
       O.add(oTropCher);

       // Solution initiale : sac avec l'objet peu coûteux
       List<Objet> S = new ArrayList<>();
       S.add(oOk);

       // Budgets insuffisants pour accepter oTropCher
       int[] budgets = new int[]{3, 3, 3};

       HillClimbingS solver = new HillClimbingS();

       SacADos resultat = solver.solveAlea(S, O, budgets);

       List<Objet> objetsSolution = resultat.getObjets();

       assertTrue(objetsSolution.contains(oOk),
               "La solution doit contenir l'objet qui respecte les budgets.");
       assertFalse(objetsSolution.contains(oTropCher),
               "La solution ne doit pas contenir l'objet trop coûteux.");
   }



}
