package sacADos;

import java.io.FileNotFoundException;
import java.util.Arrays;

import sacADos.SacADos;
import sacADos.Objet;
import sacADos.VersSacADos;
import solveur.glouton.GloutonAjoutComparator;
import solveur.glouton.GloutonAjoutSolver;
import solveur.glouton.GloutonRetraitSolver;

public class TestFichierVersSacADos {
	    public static void main(String[] args) throws FileNotFoundException {
	        VersSacADos vs = new VersSacADos();
	        SacADos s = vs.FichierVersSacADos("pb5.dat");

	        System.out.println("Dimension = " + s.getDimension());
	        System.out.println("Budgets : " + Arrays.toString(s.getBudgets()));
	        for (Objet o : s.getObjets()) {
	            System.out.println("Objet : utilité = " + o.getUtilite()
	                    + ", coûts = " + Arrays.toString(o.getCouts()));
	        }
	        // 2) Création du solveur glouton (retrait)
	        GloutonAjoutComparator comp =
	                new GloutonAjoutComparator(s.getDimension());
	        GloutonAjoutSolver ajoutSolver =
	                new GloutonAjoutSolver(comp);
	        GloutonRetraitSolver retraitSolver =
	                new GloutonRetraitSolver(ajoutSolver);

	        // 3) Application du glouton par retrait
	        SacADos solution = retraitSolver.solve(s);

	        // 4) Affichage de la solution
	        System.out.println("\n=== SOLUTION GLOUTON RETRAIT ===");
	        System.out.println("Objets sélectionnés :");

	        for (Objet o : solution.getObjets()) {
	            System.out.println("Objet : utilité = " + o.getUtilite()
	                    + ", coûts = " + Arrays.toString(o.getCouts()));
	        }
	    
	    }
	    	
	

}
