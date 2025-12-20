package solveur.glouton;
/**
* À partir d’une liste d’objets, on les trie ( içi nouus avons choisi le selection sort étudié en cours d'algorithme en L1) selon le comparator déjà défini, puis parcourt cette liste dans cet ordre
* en ajoutant chaque objet tant que les trois contraintes de budget sont respectées. La méthode renvoie un ensemble d’objets sélectionnés de façon gloutonne.
*/
import sacADos.Objet;
import sacADos.SacADos;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Collections;

/**
* @author Zein
* @version 1
*
* */

public class GloutonAjoutSolver{
	private Comparator<Objet> comparator;
	
	/** Constructeur
	 * @param comparator comparateur utilisé
	 *
	 * */

	public GloutonAjoutSolver(Comparator<Objet> comparator) {
		if (comparator == null) {
            throw new IllegalArgumentException("Erreur : le comparateur ne peut pas être null.");
        }
		this.comparator = comparator;
	}
	
	
	/** Méthode qui applique la méthode de résolution gloutonne par ajout afin de déterminer un sous-ensemble d'objets qui rassemble les objets les plus intéressants tout en respectant les contraintes de budget
	 * @param objets liste des objets dont il faut extraire un sous-ensemble qui sera la solution de notre problème
	 * @param budgets tableau des différents budgets à respecter
	 * @return solution sous-ensemble d'objets solution de notre problème
	 * */

	public SacADos solve(SacADos sac) { 
		if (sac == null) {
	        throw new IllegalArgumentException("Erreur : le sac à dos fourni est null.");
	    }
		int k=sac.getDimension();
		if (k <= 0) {
	        throw new IllegalArgumentException("Erreur : dimension du sac invalide.");
	    }
		int[] budgets=sac.getBudgets();
		 if (budgets == null || budgets.length != k) {
		        throw new IllegalArgumentException("Erreur : budgets incompatibles avec la dimension du sac.");
		    }
		List<Objet> objets = sac.getObjets();
		if (objets == null) {
		    throw new IllegalArgumentException("Erreur : la liste d'objets est null.");
		 }
		List<Objet> copie = new ArrayList<>(sac.getObjets());
	    Collections.sort(copie, comparator);
	    int[] somme= new int[k];
	    for(int i=0;i<k;i++) {
	    	somme[i]=0;
	    }
	    
	    List<Objet> solution = new ArrayList<>();
	    for (Objet o : copie) {
	    	if (o == null) {
                throw new IllegalArgumentException("Erreur : un objet null a été rencontré.");
            }
	    	int[] c = o.getCouts();
	    	if (c == null || c.length != k) {
                throw new IllegalArgumentException("Erreur : l'objet " + o.getId() + " a des coûts incompatibles avec la dimension du sac.");
            }
	    	Boolean test=true;
	    	for(int i=0;i<k;i++) {
	    		if (somme[i]+c[i]>budgets[i]) {
	    			test=false;
	    		}
	    	}
	        if (test){
	        	solution.add(o);
	        	for(int i=0;i<k;i++) {
	        		somme[i]+=c[i];
	        	}
	        }
	    }
	    
	    
	    SacADos sacAjout=new SacADos(k,budgets,solution);
	    return sacAjout;
	}

}
