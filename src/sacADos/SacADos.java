package sacADos;

import java.util.ArrayList;
import java.util.List;

/**
* @author Lydia Chloe Zein
**/

/**
 * Classe représentant un sac à dos.
 * Elle regroupe l’ensemble des objets ainsi que les budgets associés à chaque contrainte.
 */

public class SacADos {

	private int dimension;
	private int[] budgets; 

	private List<Objet> objets = new ArrayList<>();
	
	
	public SacADos() {
		
	}
	
	/** Constructeur
	 * @param dimension dimension du sac
	 * @param budgets tableau avec les budgets du sac 
	 * @param objets liste d'objets contenue dans le sac à dos
	 * */
	public SacADos(int dimension, int[] budgets, List<Objet> objets ) {
		
		if (dimension <= 0) {
	        throw new IllegalArgumentException("Erreur: La dimension du sac doit être strictement positive");
	    }

	    if (budgets == null) {
	        throw new IllegalArgumentException("Erreur: Le tableau des budgets ne peut pas être null");
	    }

	    if (budgets.length != dimension) {
	        throw new IllegalArgumentException(
	            "Erreur: Le nombre de budgets ne correspond pas à la dimension du sac"
	        );
	    }
	    
	    for (Objet o : objets) {
	        if (o == null) {
	            throw new IllegalArgumentException("Erreur: La liste contient un objet null");
	        }

	        if (o.getCouts().length != dimension) {
	            throw new IllegalArgumentException("Erreur: L'objet " + o.getId() + " a une dimension de coûts incompatible avec le sac");
	        }
	    }
		
		
		
		this.dimension = dimension; // nombre de budgets
		this.budgets = budgets;
		this.objets = objets;
		
	}

	/** getter pour l'attribut dimension
	 * @return dimension
	 *
	 * */
	public int getDimension() {
       return dimension;
	}


	/** getter pour l'attribut budgets
	 * @return budgets
	 *
	 * */
    public int[] getBudgets() {
    	if (budgets == null) {
            throw new IllegalStateException("Erreur: Les budgets ne sont pas initialisés");
        }
       return budgets;
    }


    /** getter pour l'attribut objets
	 * @return objets
	 *
	 * */
    public List<Objet> getObjets() {
       return objets;
    }


}
