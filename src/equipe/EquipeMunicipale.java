package equipe;

public class EquipeMunicipale {
	private Evaluateur evaluateur1;
	private Evaluateur evaluateur2;
	private Evaluateur evaluateur3;
	private Elu elu;
	private Expert listeExperts[]; // voir si faire une array list à la place

	// voir si ajouter attribut liste avec les 3 budgets
	
	public EquipeMunicipale(){
	}
	
	public EquipeMunicipale(Evaluateur evaluateur1, Evaluateur evaluateur2, Evaluateur evaluateur3, Elu elu, Expert listeExperts[]){

		this.evaluateur1 = evaluateur1;
		this.evaluateur2 = evaluateur2;
		this.evaluateur3 = evaluateur3;
		this.elu = elu;
		this.listeExperts = listeExperts; 


	}
	
	public boolean projetValide(Evaluateur evaluateur1, Evaluateur evaluateur2, Evaluateur evaluateur3, Elu elu, Expert listeExperts[], Projet projet){
	}

	



}
