package equipe;
import java.util.Random;
import java.util.ArrayList;

/**
* @author Lydia Chloe Zein
**/

/**
 * Classe représentant un expert.
 * L'expert est spécialisé dans un ou plusieurs secteurs.
 */


public class Expert extends Personne{
	
    /** Liste des secteurs dans lesquels l'expert est compétent. */
	private Secteur[] listeSecteur; 
	private Random rand = new Random();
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
		
		
		if (listeSecteur == null || listeSecteur.length == 0) {
	        throw new IllegalArgumentException(
	            "Erreur : un expert doit nécessairement avoir au moins un secteur de compétence associé."
	        );
	    }

	    for (Secteur s : listeSecteur) {
	        if (s == null) {
	            throw new IllegalArgumentException(
	                "Erreur : la liste de secteurs ne doit pas contenir de valeur null."
	            );
	        }
	    }
		
		
		this.listeSecteur = listeSecteur;

	}
	
	/**
	 * Propose plusieurs projets dans les secteurs de compétence de l'expert.
	 * Le nombre de projets proposés est aléatoire.
	 *
	 * @return liste de projets proposés par l'expert
	 */
	public ArrayList<Projet> proposerProjets() {
		ArrayList<Projet> projets = new ArrayList<>();

	    // Nombre aléatoire de projets proposés par l'expert 
	    int nbProjets = 1 + rand.nextInt(30);

	    for (int i = 0; i < nbProjets; i++) {
	        Secteur secteurChoisi = listeSecteur[rand.nextInt(listeSecteur.length)];

	        String titre = "Projet " + secteurChoisi;
	        String description = "Projet proposé par un expert dans le secteur " + secteurChoisi;

	        Projet p = new Projet(titre, description, secteurChoisi, 0, 0, 0, 0);
	        projets.add(p);
	    }

	    return projets;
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
