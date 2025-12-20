package sacADos;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import equipe.Projet;
import equipe.Secteur;

import java.util.ArrayList;

public class TestProjetVersSacADos {
	
	@Test
    public void testProjetVersObjet_OK() {

        Projet p = new Projet("Piscine", "Piscine municipale",Secteur.Sport,10,5,20,3);

        VersSacADos vs = new VersSacADos();
        Objet o = vs.ProjetVersObjet(p);

        assertEquals(10, o.getUtilite());
        assertArrayEquals(new int[]{20, 3, 5}, o.getCouts());
    }

    @Test
    public void testProjetVersSacADosTypeCouts_OK() {

        ArrayList<Projet> projets = new ArrayList<>();
        projets.add(new Projet("Parc","Parc public",Secteur.Culture,8,4,10,2));

        int[] budgets = {100, 50, 30};

        VersSacADos vs = new VersSacADos();
        SacADos sac = vs.ProjetVersSacADos(projets, budgets);

        assertEquals(3, sac.getDimension());
        assertEquals(1, sac.getObjets().size());
        assertArrayEquals(budgets, sac.getBudgets());
    }

    /* 
     * TESTS OPTION 2 : budgets par secteur
      */

    @Test
    public void testProjetVersSacADosSecteur_OK() {

        ArrayList<Projet> projets = new ArrayList<>();
        projets.add(new Projet("Hopital","Extension hopital",Secteur.Sante,15,6,40,5));

        int[] budgets = {200, 150, 100, 80, 120};

        VersSacADos vs = new VersSacADos();
        SacADos sac = vs.ProjetVersSacADosSecteur(projets, budgets);

        assertEquals(5, sac.getDimension());
        assertEquals(1, sac.getObjets().size());

        int[] couts = sac.getObjets().get(0).getCouts();

        // seul le secteur Santé consomme le coût économique
        assertEquals(40, couts[1]);
        assertEquals(0, couts[0]);
        assertEquals(0, couts[2]);
        assertEquals(0, couts[3]);
        assertEquals(0, couts[4]);
    }

    /* 
     * TESTS DES EXCEPTIONS
     */

    @Test
    public void testProjetVersObjet_ProjetNull() {

        VersSacADos vs = new VersSacADos();

        assertThrows(IllegalArgumentException.class, () -> {vs.ProjetVersObjet(null);});
    }

    @Test
    public void testProjetVersSacADos_ListeNull() {

        VersSacADos vs = new VersSacADos();
        int[] budgets = {100, 50, 30};

        assertThrows(IllegalArgumentException.class, () -> {vs.ProjetVersSacADos(null, budgets);});
    }

    @Test
    public void testProjetVersSacADos_BudgetsNull() {

        VersSacADos vs = new VersSacADos();
        ArrayList<Projet> projets = new ArrayList<>();

        assertThrows(IllegalArgumentException.class, () -> {vs.ProjetVersSacADos(projets, null);});
    }

    @Test
    public void testProjetVersSacADos_ProjetNullDansListe() {

        ArrayList<Projet> projets = new ArrayList<>();
        projets.add(null);

        int[] budgets = {100, 50, 30};
        VersSacADos vs = new VersSacADos();

        assertThrows(IllegalArgumentException.class, () -> {vs.ProjetVersSacADos(projets, budgets);});
    }

    @Test
    public void testProjetVersSacADosSecteur_BudgetsInvalides() {

        ArrayList<Projet> projets = new ArrayList<>();
        projets.add(new Projet("Ecole","Nouvelle école",Secteur.Education,12,3,25,4));

        int[] budgetsInvalides = {100, 50}; // pas 5 secteurs

        VersSacADos vs = new VersSacADos();

        assertThrows(IllegalArgumentException.class, () -> {vs.ProjetVersSacADosSecteur(projets, budgetsInvalides);});
    }

}
