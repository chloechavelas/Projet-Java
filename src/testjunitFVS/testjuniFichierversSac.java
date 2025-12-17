package testjunitFVS;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import sacADos.Objet;
import sacADos.SacADos;
import sacADos.VersSacADos;
import solveur.glouton.GloutonAjoutComparator;
import solveur.glouton.GloutonAjoutSolver;
import solveur.glouton.GloutonRetraitSolver;

public class testjuniFichierversSac {

    @Test
    void testjunitfichierverssacados() throws Exception {

        // 1) Lire le sac depuis le fichier (comme ton main)
        VersSacADos vs = new VersSacADos();
        SacADos s = vs.FichierVersSacADos("pb5.dat");

        assertNotNull(s, "Le sac lu ne doit pas être null");
        assertTrue(s.getDimension() > 0, "Dimension doit être > 0");
        assertEquals(s.getDimension(), s.getBudgets().length, "budgets.length doit = dimension");
        assertFalse(s.getObjets().isEmpty(), "Le sac doit contenir des objets");

        // 2) Lancer glouton retrait (comme ton main)
        GloutonAjoutComparator comp = new GloutonAjoutComparator(s.getDimension());
        GloutonAjoutSolver ajoutSolver = new GloutonAjoutSolver(comp);
        GloutonRetraitSolver retraitSolver = new GloutonRetraitSolver(ajoutSolver);

        SacADos solution = retraitSolver.solve(s);

        // 3) Assertions de validité : la solution doit respecter les budgets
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
            assertTrue(totalcouts[d] <= budgets[d],
                    "Budget dépassé en dimension " + d + " : " + totalcouts[d] + " > " + budgets[d]);
        }
    }
}



