package equipe;

/**
* @author Lydia Chloe Zein
**/

/**
 * Classe abstraite représentant une personne de l'équipe municipale.
 * Une personne possède un nom, un prénom et un âge.
 * Les classes Elu, Expert et Evaluateur en héritent.
 */

public abstract class Personne {
	private String nom;
	private String prenom;
	private int age;

	
	/**
     * Constructeur vide (constructeur par défaut)
     */
	public Personne(){
	}
	
	/**
     * Constructeur permettant d'initialiser une personne.
     *
     * @param nom nom de la personne
     * @param prenom prénom de la personne
     * @param age âge de la personne
     */
	public Personne(String nom, String prenom, int age){
		
		if (nom == null || nom.isBlank()) {
	        throw new IllegalArgumentException("Erreur : le nom ne peut être une chaîne vide ou nul.");
	    }

	    if (prenom == null || prenom.isBlank()) {
	        throw new IllegalArgumentException("Erreur : le prénom ne peut être une chaîne vide ou nul.");
	    }

	    if (age < 0) {
	        throw new IllegalArgumentException("Erreur : l'âge ne peut être négatif.");
	    }

		this.nom = nom;
		this.prenom = prenom;
		this.age = age;
		


	}
	
	@Override
	public String toString() {
	    return prenom + " " + nom + "[" + age + " ans]";
	}
	

}
