package equipe;

public class Expert extends Personne{
	
    /** Liste des secteurs dans lesquels l'expert est compétent. */
	private Secteur[] listeSecteur; 
	
	 /**
     * Constructeur permettant de créer un expert.
     *
     * @param nom nom de l'expert
     * @param prenom prénom de l'expert
     * @param age âge de l'expert
     * @param listeSecteur secteurs d'expertise
     */
	public Expert(String nom, String prenom, int age, Secteur[] listeSecteur){

		super(nom, prenom, age);
		this.listeSecteur = listeSecteur;


	}
	
	@Override
	public String toString() {
	    String secteurs = "";
	    if (listeSecteur != null) {
	        for (Secteur s : listeSecteur) {
	            secteurs += s + " ";
	        }
	    }
	    return "Expert : " + super.toString() + " | Secteurs : " + secteurs;
	}	

}
