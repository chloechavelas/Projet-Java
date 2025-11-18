package sacADos;

import java.util.ArrayList;
import java.util.List;

// à completer avec méthodes, attributs, autres classes etc

public class SacADos {
	private int dimension;
	private int[] budgets = new int[3]; // voir si mettre variable à la place du 3
	private List<Objet> objets = new ArrayList<>();
	
	
	public SacADos() {
		
	}
	
	public SacADos(int dimension, int[] budgets, List<Objet> objets ) {
		
		this.dimension = dimension;
		this.budgets = budgets;
		this.objets = objets;
		
	}

}
