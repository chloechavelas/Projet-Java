package equipe;

/**
* @author Lydia Chloe Zein
**/

/**
 * Classe représentant un projet, qui est caractérisé par un bénéfice et trois coûts (économique, environnemental, social)
 */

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
		
		if (titre == null || titre.isBlank()) {
	        throw new IllegalArgumentException("Erreur : Le titre du projet ne doit pas être nul ou vide.");
	    }

	    if (description == null || description.isBlank()) {
	        throw new IllegalArgumentException("Erreur : La description du projet ne doit pas être nulle ou vide.");
	    }

	    if (secteur == null) {
	        throw new IllegalArgumentException("Erreur : Le secteur du projet ne doit pas être null.");
	    }

	    if (benefice < 0) {
	        throw new IllegalArgumentException("Erreur : Le bénéfice ne doit pas être négatif.");
	    }

	    if (coutSocial < 0 || coutEco < 0 || coutEnvironnement < 0) {
	        throw new IllegalArgumentException("Erreur : Les coûts ne doivent pas être négatifs.");
	    }

		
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
	
	/** getter pour l'attribut Secteur
	 * @return secteur
	 *
	 * */
	public Secteur getSecteur() {
	    return secteur;
	}
	
	// Setter pour chaque attribut 
	
	public void setBenefice(int benefice) {
	    this.benefice = benefice;
	}

	public void setCoutEco(int coutEco) {
	    this.coutEco = coutEco;
	}

	public void setCoutSocial(int coutSocial) {
	    this.coutSocial = coutSocial;
	}

	public void setCoutEnvironnement(int coutEnvironnement) {
	    this.coutEnvironnement = coutEnvironnement;
	}

}
