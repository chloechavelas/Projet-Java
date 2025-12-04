package solveur.glouton;

/**
* Solveur glouton par retrait.
* On part de S = tous les objets. Après tri du moins au plus intéressant,
* On retire les objets tant que les budgets ne sont pas respectés.
* Une fois S faisable, on relance un glouton par ajout pour compléter
* la solution avec les objets encore utiles qui rentrent dans les budgets.
*/
import sacADos.Objet;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe implémentant la stratégie gloutonne par retrait :
 * - tri des objets du moins au plus intéressant,
 * - retrait jusqu’au respect des budgets,
 * - puis appel d’un solveur glouton par ajout pour compléter la solution.
 */

/**
* @author Chloe
* @version 1
*
* */


public class GloutonRetraitSolver{

	private GloutonAjoutSolver ajoutSolver;
	public GloutonRetraitSolver(GloutonAjoutSolver ajoutSolver) {
		this.ajoutSolver = ajoutSolver;
	}
	
	/** 
	 * On parcourt la liste et  pour chaque position i on cherche l’objet
	 * le moins intéressant parmi les indices [i, fin] selon le comparator
	 * de retrait. Une fois trouvé, on échange cet objet avec celui placé à i.
	 * Au final, la liste est triée du moins au plus intéressant pour permettre
	 * de retirer en premier les objets qui pénalisent le plus les budgets.
	 */
	
	/**
	 * Trie les objets du moins au plus intéressant selon le comparator de retrait.
	 * Utilise un tri par sélection (selection sort).
	 * @param liste liste des objets à trier
	 * @param comp comparator définissant l'ordre du retrait
	 */
	
	private void triRetrait(List<Objet> liste, GloutonRetraitComparator comp) {
		int n = liste.size();
	    for (int i = 0; i < n; i++) {
	    	int indexMoinsBon = i;
	        for (int j = i + 1; j < n; j++) {
	        	if (comp.compare(liste.get(j), liste.get(indexMoinsBon)) < 0) {
	                   indexMoinsBon = j;
	            }
	        }
	        Objet courant = liste.get(i);
	        Objet moinsBon = liste.get(indexMoinsBon);
	        liste.set(i, moinsBon);
	        liste.set(indexMoinsBon, courant);
	    }
	}
	
	/**
	 * Calcule la somme des coûts (economique, environnemental, social)
	 * pour un ensemble d’objets.
	 * @param objets liste des objets
	 * @return tableau contenant les 3 sommes
	 */

	public int[] Sommecouts(List<Objet> objets) {
		int[] somme = new int[3];
		for (Objet o : objets) {
	    	somme[0] += o.getCouts()[0];
	        somme[1] += o.getCouts()[1]; 
	        somme[2] += o.getCouts()[2];
	    }
		return somme;
	}

	
	
	/**
	 * Vérifie si l’ensemble S dépasse au moins un des budgets.
	* La fonction retourne 1 si une des sommes des objets actuellement contenu pour un certains coût dépasse son budget associé


	 * @param S ensemble courant d’objets
	 * @param budgets budgets à respecter
	 * @return true si un dépassement est constaté
	 */

	private boolean depasseBudget(List<Objet> S, int[] budgets) {
		int[] somme = Sommecouts(S);
	    return somme[0] > budgets[0] || somme[1] > budgets[1] || somme[2] > budgets[2];
	    //là ça renvoie vrai si toutes les conditions sont respectées
	}
	
	/**
	 * Applique l’algorithme glouton par retrait :
	 * en  copiant la liste initiale,
	 * puis trier du moins au plus intéressant,
	 * et  retire les objets jusqu’à faisabilité,
	 * enfin l'algorithme complète la solution via un glouton par ajout.
	 * @param objets liste d’objets initiale
	 * @param budgets budgets à respecter
	 * @return liste d’objets constituant une solution faisable
	 */


	public List<Objet> solve(List<Objet> objets, int[] budgets) {
		List<Objet> S = new ArrayList<>(objets);//c'est pas optimal parce que je le recalcule à chaque fois donc j'aimerai bien le calculer que dans la methode tri une seule fois
	    GloutonRetraitComparator compRetrait = new GloutonRetraitComparator(budgets, S);//on transmet S au comparateur pour qu'il puisse calculer L et fmv
	    triRetrait(S, compRetrait);
	      
        List<Objet> L1 = new ArrayList<>();
        while (depasseBudget(S, budgets) && !S.isEmpty()) {
        	Objet o = S.get(0);// l'objet le moins intéressant (déjà trié)
	        L1.add(o); // on stocke l'objet retiré
	        S.remove(0); // on le retire de S
	    }

        // on enlève le dernier objet retiré pour ne pas le re-considérer dans l'ajout
	    if (!L1.isEmpty()) {
	           L1.remove(L1.size() - 1);
	    }
	    
	    int[] nvsomme= Sommecouts(S);
	    int[] nvbudgets= new int[3];
	    for(int i=0;i<3;i++) {
	    	nvbudgets[i]=budgets[i]-nvsomme[i];
	    }
	    
	    
	    List<Objet> L2 = ajoutSolver.solve(L1, nvbudgets); // fais la methode d'ajout une fois que c'est trié
	    List<Objet> resultat =new ArrayList<>(L2);
	    resultat.addAll(S);
	    return resultat;
	       
	}

}
	  