package solveur.glouton;


import java.util.Comparator;
import java.util.Random;
import sacADos.Objet;
import java.util.ArrayList;
import java.util.List;

/**
* Comparator utilisé pendant la phase de retrait.
* Il classe les objets du moins au plus intéressant en utilisant la fonction
* fmv = utilité / coût maximal
* Les objets qui aggravent le plus les dépassements de budget sont donc retirés en premier. Les égalités sont départagées par l'environnement,
* puis le social (si l'attribut cout est de taille 3), puis aléatoirement.
*/


/**
* @author Lydia Chloe Zein
**/

public class GloutonRetraitComparator implements Comparator<Objet> {
	
	
	
	private int[] budgets;
	private Random random = new Random();
	private List<Objet> S; // S = liste d'objets courante, nécessaire pour calculer L et fmv
    private final List<Integer> L;

    /**
     * Constructeur du comparator de retrait
     * @param budgets tableau des budgets
     * @param S ensemble courant d'objets
     */
	public GloutonRetraitComparator(int[] budgets, List<Objet> S) {
		if (budgets == null) {
            throw new IllegalArgumentException("Erreur : le tableau des budgets ne peut pas être null.");
        }

        if (budgets.length == 0) {
            throw new IllegalArgumentException("Erreur : le tableau des budgets est vide.");
        }

        if (S == null) {
            throw new IllegalArgumentException("Erreur : la liste d'objets S ne peut pas être null.");
        }
		
		this.budgets = budgets;
        this.S=S;
        this.L = calculerL();
	}
	
	/**
	 * Calcule L = dimensions où le dépassement de budget est maximal.
	 * @return liste des dimensions critiques
	 * Nécessite S (la liste courante) et les budgets
	 */

	private List<Integer> calculerL() {
		int[] somme = new int[budgets.length];
	
		// Somme de tous les coûts dans S
		for (Objet o : S) {
			if (o == null) {
	            throw new IllegalArgumentException("Erreur : un objet null est présent dans S.");
	        }

			int[] c = o.getCouts();
			if (c == null || c.length != budgets.length) {
	            throw new IllegalArgumentException("Erreur : les coûts de l'objet " + o.getId() + " sont incompatibles avec les budgets.");
	        }
			for(int i=0;i<budgets.length;i++) {
				somme[i]+=c[i];
			}
		}
	
		// Calcul des dépassements

		int[] depasse = new int[budgets.length];
		depasse[0]=somme[0]-budgets[0];
		int maxDep= depasse[0];
		
		for (int i = 1; i < budgets.length; i++) {
			depasse[i] = somme[i] - budgets[i];
		    if (depasse[i] > maxDep) {
		    	maxDep = depasse[i];
		    }
		}
		
		// construire L = dimensions où le dépassement est maximum
		List<Integer> L = new ArrayList<>();
		for (int i = 0; i <budgets.length ; i++) {
			if (depasse[i] == maxDep) {
				L.add(i);
			}
		}
		return L;
	}
		
	/*
	 La fonction fmv() utilise ensuite cet ensemble L : pour un objet donné, elle regarde uniquement ses coûts dans les dimensions critiques L 
	 et prend le plus grand de ces coûts. La valeur fmv(o) représente à quel point l’objet est pénalisant  dans les dimensionsdéjà problématiques. 
	 Les objets avec un fmv plus faible seront retirés en premier.
	 */
	/**
     * Calcule fmv = utilité / coût maximal dans les dimensions de L par objet donné
     * @param o objet évalué
     * @param L dimensions critiques
     * @return valeur fmv
     */	
	private double fmv(Objet o) {
		int[] c = o.getCouts();
		int maxCoutDansL = 0;
		for (int index : L) {
			if (c[index] > maxCoutDansL) {
				maxCoutDansL = c[index];
		    }
		}
		//  if (maxCoutDansL == 0) maxCoutDansL = 1 afin de pouvoir diviser par 0 après
		return (double) o.getUtilite() / maxCoutDansL;
	}

	@Override
	/**
	*Compare  les objets 2 à 2 pour retourner -1 si l’objet 1 est moins intéressant que l’objet 2 et  retourne 1 sinon
	*@param o1 objet numéro 1 à comparer
	*@param o2 objet numéro 2 à comparer
	*@return 1 ,-1 ou 0 selon les critères prédéfinis 
	**/

	public int compare(Objet o1, Objet o2) {
		if (o1 == null || o2 == null) {
            throw new IllegalArgumentException("Erreur : comparaison avec un objet null.");
        }
		double f1 = fmv(o1);
	    double f2 = fmv(o2);
	    if (f1 < f2) return -1;
	    if (f1 > f2) return 1;
	    int env1 = o1.getCouts()[1];
       int env2 = o2.getCouts()[1];
       if (env1 < env2) return -1;
	    if (env1 > env2) return 1;
       int soc1 = o1.getCouts()[2];
       int soc2 = o2.getCouts()[2];
	    if (soc1 < soc2) return -1;
       if (soc1 > soc2) return 1;
       return random.nextBoolean() ? -1 : 1;
	}

}
