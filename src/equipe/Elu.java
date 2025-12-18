package equipe;

public class Elu extends Personne{
	
	/**
	 * Constructeur d'un élu.
	 * 
	 * @param nom nom de l'élu
	 * @param prenom prénom de l'élu
	 * @param age âge de l'élu
	 */
	public Elu(String nom, String prenom, int age){
		super(nom, prenom, age);
	}
	
	@Override
	public String toString() {
	    return "Élu : " + super.toString();
	}
	
	//on espere que ca va marchermaintenant 
	
}
