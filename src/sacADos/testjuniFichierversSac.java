package sacADos;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


import solveur.glouton.GloutonAjoutComparator;
import solveur.glouton.GloutonAjoutSolver;
import solveur.glouton.GloutonRetraitSolver;

/**
* @author Lydia Chloe Zein
**/

/**
 * Classe de test JUnit permettant de vérifier la lecture d’un sac à dos depuis un fichier ainsi que la validité de la solution produite par l’algorithme glouton par retrait.
 */
public class testjuniFichierversSac {

	/**
	 * Test global : lecture du fichier, résolution, et vérification que les budgets sont respectés.
	 */
    @Test
    void testjunitfichierverssacados() throws Exception {
    	
        // Lire le sac depuis le fichier
        VersSacADos vs = new VersSacADos();
        SacADos s = vs.FichierVersSacADos("pb5.dat");

        assertNotNull(s,"Le sac lu ne doit pas être null");
        assertTrue(s.getDimension()>0, "Dimension doit être > 0");
        assertEquals(s.getDimension(), s.getBudgets().length, "budgets.length doit = dimension");
        assertFalse(s.getObjets().isEmpty(), "Le sac doit contenir des objets");

        //Lancer glouton retrait
        GloutonAjoutComparator comp =new GloutonAjoutComparator(s.getDimension());
        GloutonAjoutSolver ajoutSolver = new GloutonAjoutSolver(comp);
        GloutonRetraitSolver retraitSolver= new GloutonRetraitSolver(ajoutSolver);

        SacADos solution =retraitSolver.solve(s);

        // la solution doit respecter les budgets
        assertNotNull(solution, "La solution ne doit pas être null");

        int k = s.getDimension();
        int[] budgets = s.getBudgets();
        int[] totalcouts = new int[k];

        for (Objet o : solution.getObjets()) {
            assertEquals(k, o.getCouts().length, "Chaque objet doit avoir k coûts");
            for (int d = 0; d < k; d++) {
                totalcouts[d] += o.getCouts()[d];
            }
        }

        for (int d = 0; d < k; d++) {
            assertTrue(totalcouts[d] <= budgets[d],"La somme de chaque cout est inferieur au budget fixé");
        }
    }
}



