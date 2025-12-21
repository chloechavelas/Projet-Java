package sacADos;
import java.util.List;

/**
* @author Lydia Chloe Zein
**/

/**
 * Classe représentant les objets, caractérisé par leur utilité et leurs coûts notamment.
 */

public class Objet {

	private int utilite;
	private int[] couts; 
	private int id; // Identifiant de l'objet
	private static int count = 0;
	
	public Objet() {}
	
	/** Constructeur
	 * @param utilite utilité de l'objet
	 * @param couts tableau avec les trois coûts de l'objet (économique, environnemental, social)
	 * */

	public Objet(int utilite, int[] couts) {
		
		if (couts == null) {
	        throw new IllegalArgumentException("Erreur: Le tableau des coûts ne peut pas être null");
	    }

	    if (couts.length == 0) {
	        throw new IllegalArgumentException("Erreur: Le tableau des coûts doit contenir au moins un élément");
	    }
		
		this.utilite=utilite;
		this.couts=couts;
		this.id = count;
		count++;
	
		
	}
	
	// Méthode utilitaire pour afficher un objet sac à dos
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
		 if (couts == null) {
		        throw new IllegalStateException("Erreur: Les coûts de l'objet ne sont pas initialisés");
		    }
  		return couts;
	 }
	
	/** getter pour l'attribut id
	 * @return id
	 *
	 * */
	 public int getId() {
  		return id;
	 }
	 
	 /**
	  * Indique si un ensemble d'objet respecte un budget donné
	  * @param objets
	  * @param B : bugets à ne pas dépasser
	  * @param C : indice du coût lié au budget
	  * @return true si la liste d'objet respecte le budget donné et false sinon
	  */
	 public static boolean respectBudget(List<Objet> objets, int B, int C) {
		 
		 if (objets == null) {
		        throw new IllegalArgumentException("Erreur: La liste d'objets ne peut pas être null");
		  }

		  if (C < 0) {
		        throw new IllegalArgumentException("Erreur: l'indice de coût ne peut pas être négatif");
		   }
		 
		 int sommeCout = 0;
		 for (Objet o : objets) {
			 
			 if (o == null) {
		            throw new IllegalArgumentException("La liste contient un objet null");
		        }

		      
			 
			 if (C >= o.getCouts().length) {
		            throw new IllegalArgumentException(
		                "l'indice de coût " + C + " est hors limites pour l'objet " + o.getId());
		        }
			 
		      
			 int coutO = o.getCouts()[C];
			 sommeCout += coutO;
			 
		    }
		 
		 if (sommeCout <= B) {
			 return true;
		 }
		 
		 return false;
		 
	 }


}
