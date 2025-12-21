package HillClimbing;

import java.util.List;

import sacADos.Objet;

/**
* @author Lydia Chloe Zein
**/

/**
 * Classe représentant un voisin.
 * Cette classe permet d’implémenter certaines méthodes propres au type ‘Voisin’ qui correspond à une liste d'objets.
 */

public class Voisin {
	
	private List<Objet> voisin;
	
	/**
	 * constructeur de la classe Voisin
	 * @param voisin
	 */
	public Voisin(List<Objet> voisin) {
		
		if (voisin == null) {
	        throw new IllegalArgumentException("Erreur : La liste 'voisin' ne doit pas être null.");
	    }
		this.voisin = voisin;
	}
	
	/**
	 * Getter de l'attribut voisin
	 * @return
	 */
	public List<Objet> getVoisin(){
		return voisin;
	}
	
	/**
	 * Indique si tous les voisins respectent les contraintes de coûts associées à chacun des différents budgets
	 * @param budgets
	 * @return true si le voisin est recevable et false sinon
	 */
	public boolean estRecevable(int[] budgets) {
		
		if (budgets == null) {
	        throw new IllegalArgumentException("Erreur : Le tableau budgets ne doit pas être null.");
	    }
	    if (budgets.length == 0) {
	        throw new IllegalArgumentException("Erreur : Le tableau budgets ne doit pas être vide.");
	    }
	    for (int budget : budgets) {
	        if (budget < 0) {
	            throw new IllegalArgumentException("Erreur : Un budget ne peut pas être négatif.");
	        }
	    }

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
