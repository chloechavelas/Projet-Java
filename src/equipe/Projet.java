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

	public Projet(String titre, String description,  Secteur secteur, int benefice, int coutSocial, int coutEco, int coutEnvironnement){

		this.titre = titre;
		this.description = description;
		this.secteur = secteur;
		this.benefice = benefice;
		this.coutSocial = coutSocial;
		this.coutEco = coutEco;
		this.coutEnvironnement = coutEnvironnement;

	}

	
	

	

}
