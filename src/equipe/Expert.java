package equipe;

public class Expert extends Personne{
	private Secteur[] listeSecteur; // voir si faire arraylist à la place
	
	public Expert(String nom, String prenom, int age, Secteur[] listeSecteur){

		super(nom, prenom, age);
		this.listeSecteur = listeSecteur;


	}


	public Projet propositionProjet(Projet projet){} // à compléter
	

}
