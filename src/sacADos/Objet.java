package sacADos;

/**
* @author Lydia
* @version 1
*
* */

public class Objet {

	private int utilite;
	private int[] couts = new int[3];// a enlever 
	private int id; // identifiant
	private static int count = 0;
	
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
	    System.out.println(
	        "Objet id=" + this.getId() +
	        ", utilité=" + this.getUtilite() +
	        ", coûts [eco, env, soc] = [" + c[0] + ", " + c[1] + ", " + c[2] + "]"
	    );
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


}
