package HillClimbing;

import java.util.List;

import sacADos.Objet;

public class Voisin {
	
	private List<Objet> voisin;
	
	/**
	 * 
	 * @param voisin
	 */
	public Voisin(List<Objet> voisin) {
		this.voisin = voisin;
	}
	
	/**
	 * 
	 * @return
	 */
	public List<Objet> getVoisin(){
		return voisin;
	}
	
	
	/**
	 * 
	 * @param budgets
	 * @return
	 */
	
	// à modifier pour adapter à liste budegts de pas forcément trois couts
	/**public boolean estRecevable(int[] budgets) {
		
		// vérification des contraintes de budget pour chaque budget
		// fonction qui prend une liste d'objet et un entier B et vérifie que la somme des coût d'un tel budget est inférieur à B
		
		
		int budgetEco = budgets[0];
		int budgetEnv = budgets[1];
		int budgetSoc = budgets[2];
		
		// ordre défini arbitrairement, voir si modifier pour généraliser le problème
		int indEco = 0;
		int indEnv = 1;
		int indSoc = 2;
		
		boolean respectEco = Objet.respectBudget(voisin, budgetEco, indEco);
		boolean respectEnv = Objet.respectBudget(voisin, budgetEnv, indEnv);
		boolean respectSoc = Objet.respectBudget(voisin, budgetSoc, indSoc);
		
		return respectEco && respectEnv && respectSoc;
		
		
	}
	
	//
	///
	///
	 */
	
	/**
	 * 
	 * @param budgets
	 * @return
	 */
	public boolean estRecevable(int[] budgets) {

	    //  budgets.length == nombre de dimensions de coût
	    for (int indCout = 0; indCout < budgets.length; indCout++) {

	        int budget = budgets[indCout];

	        boolean recevable = Objet.respectBudget(voisin, budget, indCout);

	        if (!recevable) {
	            // dès qu'un budget n'est pas respecté, le voisin n'est pas recevable
	            return false;
	        }
	    }

	    // cas où tous les budgets sont respectés
	    return true;
	}

	
	
	/**
	 * Calcule la somme totale des utilités de tous les objets contenus dans une liste
	 * @return sommeUtiliteV 
	 */
	public int ObjectifVoisin() {
		// calcule somme des utilités de tous les objets de la liste V
		
		int sommeUtiliteV = 0;
		
		for (Objet v : voisin) {
			
			sommeUtiliteV += v.getUtilite();
	       
	    }
		
		return sommeUtiliteV;
	}
	
	
	
	
	
	
	
	
}
