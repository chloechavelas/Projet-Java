package solveur.glouton;

/**
* Solveur glouton par retrait.
* On part de S = tous les objets. Après tri du moins au plus intéressant,
* On retire les objets tant que les budgets ne sont pas respectés.
* Une fois S faisable, on relance un glouton par ajout pour compléter
* la solution avec les objets encore utiles qui rentrent dans les budgets.
*/
import sacADos.Objet;
import sacADos.SacADos;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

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
		if (ajoutSolver == null) {
            throw new IllegalArgumentException("Le solveur par ajout ne peut pas être null.");
        }

		this.ajoutSolver = ajoutSolver;
	}
	
	/**
	 * Calcule la somme des coûts (economique, environnemental, social)
	 * pour un ensemble d’objets.
	 * @param objets liste des objets
	 * @return tableau contenant les 3 sommes
	 */

	public int[] Sommecouts(List<Objet> objets, int k) {
		if (objets == null) {
            throw new IllegalArgumentException("La liste d'objets est null.");
        }
		int[] somme = new int[k];
		for (Objet o : objets) {
			if (o == null) {
                throw new IllegalArgumentException("Objet null dans la liste.");
            }
			int[] couts = o.getCouts();
            if (couts.length != k) {
                throw new IllegalArgumentException("Dimension des coûts incompatible.");
            }
	    	for(int i=0; i<k;i++) {
	    		somme[i]+=o.getCouts()[i];
	    	}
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

	private boolean depasseBudget(List<Objet> S, int[] budgets,int k) {
		int[] somme = Sommecouts(S,k);
		Boolean test=false;
		for(int i=0; i<k; i++) {
			if (somme[i]>budgets[i]) {
				test=true;
			}
		}
	    return test;
	    //Renvoie vrai si toutes les conditions sont respectées
	}
	
	/**
	 * Applique l’algorithme glouton par retrait : en  copiant la liste initiale, puis trier du moins au plus intéressant,
	 * et  retire les objets jusqu’à faisabilité, enfin l'algorithme complète la solution via un glouton par ajout.
	 * @param objets liste d’objets initiale
	 * @param budgets budgets à respecter
	 * @return liste d’objets constituant une solution faisable
	 */


	public SacADos solve(SacADos sac) {
		if (sac == null) {
            throw new IllegalArgumentException("Le sac fourni est null.");
        }
		int k=sac.getDimension();
        if (k <= 0) {
            throw new IllegalArgumentException("Dimension du sac invalide.");
        }
		int[] budgets=sac.getBudgets();
		if (budgets == null || budgets.length != k) {
            throw new IllegalArgumentException("Budgets incompatibles avec la dimension.");
        }



		List<Objet> S = new ArrayList<>(sac.getObjets());
	    GloutonRetraitComparator compRetrait = new GloutonRetraitComparator(budgets, S);//On transmet S au comparateur pour qu'il puisse calculer L et fmv

	    Collections.sort(S, compRetrait);
        List<Objet> L1 = new ArrayList<>();
        while (depasseBudget(S, budgets, k) && !S.isEmpty()) {
        	Objet o = S.get(0);// Objet le moins intéressant (déjà trié)
	        L1.add(o); // On stocke l'objet retiré
	        S.remove(0); // On le retire de S
	    }

        // On enlève le dernier objet retiré pour ne pas le reconsidérer dans l'ajout
	    if (!L1.isEmpty()) {
	           L1.remove(L1.size() - 1);
	    }
	    
	    int[] nvsomme= Sommecouts(S, k);
	    int[] nvbudgets= new int[k];
	    for(int i=0;i<k;i++) {
	    	nvbudgets[i]=budgets[i]-nvsomme[i];
	    }
	    
	    SacADos sacL1 = new SacADos(k, nvbudgets, L1);
        SacADos L2 = ajoutSolver.solve(sacL1);

	    List<Objet> resultat =new ArrayList<>(L2.getObjets());
	    resultat.addAll(S);
	    SacADos sacfinal= new SacADos(k,budgets, resultat);
	    return sacfinal;
	       
	}

}
	  