package solveur.glouton;
/**
* À partir d’une liste d’objets, on les trie ( içi nouus avons choisi le selection sort étudié en cours d'algorithme en L1) selon le comparator déjà défini, puis parcourt cette liste dans cet ordre
* en ajoutant chaque objet tant que les trois contraintes de budget sont respectées. La méthode renvoie un ensemble d’objets sélectionnés de façon gloutonne.
*/
import sacADos.Objet; 
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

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
	       this.comparator = comparator;
	}
	
	/** trie une liste d'objets du plus intéressant au moins intéressant en utilisant un algorithme de tri par sélection (selon un critère défini par le comparator)
	 * @param liste liste d'objets à comparer
	 * @param comp comparator à utiliser
	 *
	 * */
	// Tri (tri par sélection)
	private void tri(List<Objet> liste, Comparator<Objet> comp) {
		int n = liste.size();
	    for (int i = 0; i < n; i++) {
	    	int indexMeilleur = i;
	        for (int j = i + 1; j < n; j++) {
	        	if (comp.compare(liste.get(j), liste.get(indexMeilleur)) < 0) {
	        		indexMeilleur = j;
	            }
	        }
	        // échange
	        Objet elementCourant = liste.get(i);
	        Objet meilleurElement = liste.get(indexMeilleur);
	        liste.set(i, meilleurElement);
	        liste.set(indexMeilleur, elementCourant);
	    }
	}
	/** méthode qui applique la méthode de résolution gloutonne par ajout afin de déterminer un sous-ensemble d'objet qui rassemblent les objets les plus intéressants tout en respectant les contraintes de budget
	 * @param objets liste des objets dont il faudra extraire un sous-ensemble qui sera la solution de notre problème
	 * @param budgets tableau des différents budgets à respecter
	 * @return solution sous-ensemble d'objets solution de notre problème
	 * */

public List<Objet> solve(List<Objet> objets, int[] budgets) { 
			
		List<Objet> copie = new ArrayList<>(objets);
	    tri(copie, comparator);
	    int sommeFin = 0, sommeEco = 0, sommeSocial = 0;
	    List<Objet> solution = new ArrayList<>();
	    for (Objet o : copie) {
	    	int[] c = o.getCouts();
	        if (sommeFin + c[0] <= budgets[0] && sommeEco + c[1] <= budgets[1] && sommeSocial + c[2] <= budgets[2]) {
	        	solution.add(o);
	            sommeFin += c[0];
	            sommeEco += c[1];
	            sommeSocial += c[2];
	        }
	    }
	   return solution;
	}




}
