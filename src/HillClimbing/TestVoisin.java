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


public class TestVoisin {
	
	// test estRecevable
	
	// test OjectifVoisin
	
	/**
     * Cas 1 : tous les budgets sont respectés → estRecevable doit renvoyer true.
     */
    @Test
    public void testEstRecevable_TousBudgetsRespectes() {

        // Création d'objets avec utilité et coûts [eco, env, soc]
        Objet o1 = new Objet(10, new int[]{2, 3, 1});
        Objet o2 = new Objet(5,  new int[]{1, 1, 1});

        List<Objet> solution = new ArrayList<>();
        solution.add(o1);
        solution.add(o2);
        Voisin voisin = new Voisin(solution);

        // Budgets suffisants pour toutes les dimensions
        int[] budgets = new int[]{5, 5, 3};
        // dimension 0 : 2 + 1 = 3 ≤ 5
        // dimension 1 : 3 + 1 = 4 ≤ 5
        // dimension 2 : 1 + 1 = 2 ≤ 3

        boolean resultat = voisin.estRecevable(budgets);

        assertTrue(resultat,
                "Le voisin devrait être recevable quand tous les budgets sont respectés.");
    }
    
    
    
    /**
     * Cas 2 : au moins un budget est dépassé → estRecevable doit renvoyer false.
     */
    @Test
    public void testEstRecevable_BudgetDepasse() {

        Objet o1 = new Objet(10, new int[]{2, 3, 1});
        Objet o2 = new Objet(5,  new int[]{1, 1, 1});

        List<Objet> solution = new ArrayList<>();
        solution.add(o1);
        solution.add(o2);
        Voisin voisin = new Voisin(solution);

        // On met volontairement des budgets trop petits
        int[] budgets = new int[]{3, 3, 1};
        // dim 0 : 2 + 1 = 3 ≤ 3 → OK
        // dim 1 : 3 + 1 = 4 > 3 → pas OK
        // dim 2 : 1 + 1 = 2 > 1 → pas OK

        boolean resultat = voisin.estRecevable(budgets);

        assertFalse(resultat,
                "Le voisin ne devrait PAS être recevable quand au moins un budget est dépassé.");
    }
    
    /**
     * Cas 3 : voisin vide → normalement recevable (aucun coût ne dépasse un budget).
     */
    @Test
    public void testEstRecevable_Vide() {

        List<Objet> solutionVide = new ArrayList<>();
        Voisin voisin = new Voisin(solutionVide);

        int[] budgets = new int[]{1, 1, 1};

        boolean resultat = voisin.estRecevable(budgets);

        assertTrue(resultat,
                "Un voisin vide devrait être recevable (tous les coûts sont nuls).");
    }
    
    
    
    /**
     * Cas 1 : un voisin contenant plusieurs objets.
     * On vérifie que la somme des utilités est correcte.
     */
    @Test
    public void testObjectifVoisin_SommeCorrecte() {

        // On crée quelques objets avec utilité et coûts associés
        Objet o1 = new Objet(10, new int[]{1,2,3});
        Objet o2 = new Objet(5,  new int[]{0,1,0});
        Objet o3 = new Objet(7,  new int[]{2,2,1});

        List<Objet> liste = new ArrayList<>();
        liste.add(o1);
        liste.add(o2);
        liste.add(o3);

        Voisin voisin = new Voisin(liste);

        int resultat = voisin.ObjectifVoisin();

        assertEquals(22, resultat, 
            "La somme des utilités devrait être 10 + 5 + 7 = 22");
    }
    
    
    /**
     * Cas 2 : voisin contenant un seul objet.
     */
    @Test
    public void testObjectifVoisin_UnSeulObjet() {

        Objet o1 = new Objet(8, new int[]{1, 1, 1});

        List<Objet> liste = new ArrayList<>();
        liste.add(o1);

        Voisin voisin = new Voisin(liste);

        int resultat = voisin.ObjectifVoisin();

        assertEquals(8, resultat,
            "Avec un seul objet d'utilité 8, la somme doit être 8.");
    }
    
    
    /**
     * Cas 3 : voisin vide → somme des utilités = 0.
     */
    @Test
    public void testObjectifVoisin_Vide() {

        List<Objet> listeVide = new ArrayList<>();

        Voisin voisin = new Voisin(listeVide);

        int resultat = voisin.ObjectifVoisin();

        assertEquals(0, resultat, 
            "La somme des utilités d'un voisin vide doit être 0.");
    }

    
    
    /**
     * Cas 4 : objets avec utilité zéro.
     */
    @Test
    public void testObjectifVoisin_UtilitesZero() {

        Objet o1 = new Objet(0, new int[]{1,1,1});
        Objet o2 = new Objet(0, new int[]{2,2,2});

        List<Objet> liste = new ArrayList<>();
        liste.add(o1);
        liste.add(o2);

        Voisin voisin = new Voisin(liste);

        int resultat = voisin.ObjectifVoisin();

        assertEquals(0, resultat,
            "Si toutes les utilités sont nulles, la somme doit être 0.");
    }
    
    
    

}
