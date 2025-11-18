package sacADos;
//à completer avec méthodes, attributs, autres classes etc

public class Objet {

	private int utilite;
	private int[] couts = new int[3]; // voir si initialisé une variable couts si on ajoute des couts en variable final
	private int id; // identifiant
	private static int count = 0;
	
	public Objet() {}
	
	public Objet(int utilite, int[] couts) {
		
		this.utilite=utilite;
		this.couts=couts;
		this.id = count;
		count++;
	
		
	}
	

}
