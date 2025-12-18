package equipe;

public class Projet {
	private String titre;
	private String description;
	private Secteur secteur;
	private int benefice;
	private int coutSocial;
	private int coutEco;
	private int coutEnvironnement;

	public Projet(){
	}

	/**
     * Constructeur permettant de créer un projet complet.
     *
     * @param titre nom du projet
     * @param description description textuelle
     * @param secteur secteur concerné
     * @param benefice bénéfice attendu
     * @param coutSocial coût social
     * @param coutEco coût économique
     * @param coutEnvironnement coût environnemental
     */
	
	public Projet(String titre, String description,  Secteur secteur, int benefice, int coutSocial, int coutEco, int coutEnvironnement){

		this.titre = titre;
		this.description = description;
		this.secteur = secteur;
		this.benefice = benefice;
		this.coutSocial = coutSocial;
		this.coutEco = coutEco;
		this.coutEnvironnement = coutEnvironnement;

	}
	@Override
	public String toString() {
	    return "Projet : " + titre +
	    		"\n * Description :" + description +
	           " \n * Secteur : " + secteur +
	           " \n * Bénéfice : " + benefice +
	           " \n * Coûts Social/Eco/Env : " +
	           coutSocial + "/" + coutEco + "/" + coutEnvironnement ;
	} 
	
	
	/** getter pour l'attribut bénéfice
	 * @return benefice
	 *
	 * */
	public int getBenefice() {
 		 return benefice;
	}
	
	/** getter pour l'attribut coutEco
	 * @return coutEco
	 *
	 * */
	public int getCoutEco() {
 		 return coutEco;
	}
	
	/** getter pour l'attribut coutEnvironnement
	 * @return coutEnvironnement
	 *
	 * */
	public int getCoutEnvironnement() {
 		 return coutEnvironnement;
	}
	
	/** getter pour l'attribut coutSocial
	 * @return coutSocial
	 *
	 * */
	public int getCoutSocial() {
 		 return coutSocial;
	}

}
