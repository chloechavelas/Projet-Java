package sacADos;
import java.util.List;

/**
* @author Lydia
* @version 1
*
* */

public class Objet {

	private int utilite;
	private int[] couts;// a enlever 
	private int id; // identifiant
	private static int count = 0;
	
	//faire erreur pour que nb cout = taille budget
	
	public Objet() {}
	
	/** Constructeur
	 * @param utilite utilité de l'objet
	 * @param couts tableau avec les trois coûts de l'objet (économique, environnemental, social)
	 *
	 * */

	public Objet(int utilite, int[] couts) {
		
		this.utilite=utilite;
		this.couts=couts;
		this.id = count;
		count++;
	
		
	}
	
	// petite fonction utilitaire pour afficher un objet sac à dos
	public void afficherObjet() {
	    int[] c = this.getCouts();
	    if(c.length==3) {
	    	System.out.println(
	    			"Objet id=" + this.getId() +
	    			", utilité=" + this.getUtilite() +
	    			", coûts [eco, env, soc] = [" + c[0] + ", " + c[1] + ", " + c[2] + "]"
	    			);
	    }
	    if(c.length==5) {
	    	System.out.println(
	    			"Objet id=" + this.getId() +
	    			", utilité=" + this.getUtilite() +
	    			", coûts [Sport, Sante, Education, Culture, AttractiviteEco] = [" + c[0] + ", " + c[1] + ", " + c[2] + ", " + c[3] + ", " + c[4] + "]"
	    	);
	    }
	    else {
	    	System.out.println("Objet id=" + this.getId() + ", utilité=" + this.getUtilite() + ", coûts = [");
	    	for(int i=0; i<c.length; i++) {
	    		System.out.println(c[i]+", ");
	    	}
	    	System.out.println("]");
	    
	    }
	}

	/** getter pour l'attribut utilite
	 * @return utilite
	 *
	 * */
	public int getUtilite() {
 		 return utilite;
	}
	
	/** getter pour l'attribut couts
	 * @return couts
	 *
	 * */
	public int[] getCouts() {
  		return couts;
	 }
	
	/** getter pour l'attribut id
	 * @return id
	 *
	 * */
	 public int getId() {
  		return id;
	 }
	 
	 //méthode à ajouter dans git
	 // voir si déplacer dans sac plutôt
	 // à tester
	 /**
	  * Indique si un ensemble d'objet respecte un budget donné
	  * @param objets
	  * @param B : bugets à ne pas dépasser
	  * @param C : indice du coût lié au budget
	  * @return true si la liste d'objet respecte le budget donné et false sinon
	  */
	 public static boolean respectBudget(List<Objet> objets, int B, int C) {
		 
		 int sommeCout = 0;
		 for (Objet o : objets) {
		      
			 int coutO = o.getCouts()[C];
			 sommeCout += coutO;
			 
		    }
		 
		 if (sommeCout <= B) {
			 return true;
		 }
		 
		 return false;
		 
	 }


}
