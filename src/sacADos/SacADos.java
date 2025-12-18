package sacADos;

import java.util.ArrayList;
import java.util.List;


/**
* @author Lydia
* @version 1
*
* */

public class SacADos {
	private int dimension; // à inialiser à 3 par défaut ou bien on initialise justement la liste de budgets en fonction de la dimension ? (voir si ça implique d'autres changements)
	private int[] budgets = new int[3]; 
	private List<Objet> objets = new ArrayList<>();
	
	
	public SacADos() {
		
	}
	
	/** Constructeur
	 * @param dimension dimension du sac
	 * @param budgets tableau avec les trois budgets du sac (économique, environnemental, social)
	 * @param objets liste d'objets contenu dans le sac à dos
	 * */
	public SacADos(int dimension, int[] budgets, List<Objet> objets ) {
		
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
