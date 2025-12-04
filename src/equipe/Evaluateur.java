package equipe;

public class Evaluateur extends Personne{
	/**
     * Constructeur d'un évaluateur.
     *
     * @param nom nom de l'évaluateur
     * @param prenom prénom de l'évaluateur
     * @param age âge de l'évaluateur
     */
	public Evaluateur(String nom, String prenom, int age){
		super(nom, prenom, age);
	}
	
	
	@Override
	public String toString() {
	    return "Evaluateur : " + super.toString();
	}

}
