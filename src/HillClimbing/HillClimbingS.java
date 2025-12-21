package HillClimbing;

import java.util.List; 
import java.util.ArrayList;
import sacADos.Objet;
import sacADos.SacADos;
import java.util.Collections;

/**
* @author Lydia Chloe Zein
**/

/**
 * Classe implémentant la méthode de Hill Climbing
 * Cette classe manipule des voisins, implémente des fonctions qui gèrent des listes d’objets et permet d’améliorer une solution optimale, 
 * ici obtenue au préalable grâce aux méthodes gloutonnes. 
 */



public class HillClimbingS {
	
	
	
	/**
	 * Permet d'obtenir une liste qui contient les objets de O qui ne sont pas dans S
	 * @param O Liste d'objets principale
	 * @param S Liste d'objet que l'on ne souhaite pas avoir avoir dans notre ensemble final
	 * @return une liste d'objet contenant les éléments de O qui ne sont pas dans S (O\S)
	 */
	public List<Objet> Difference(List<Objet> O, List<Objet> S){
		
		if (O == null) {
		    throw new IllegalArgumentException("Erreur : La liste O ne doit pas être null.");
		}
		if (S == null) {
		    throw new IllegalArgumentException("Erreur : La liste S ne doit pas être null.");
		}
		
		for (Objet o : O) {
		    if (o == null) {
		        throw new IllegalArgumentException("Erreur : La liste O ne doit pas contenir null.");
		    }
		}
		for (Objet s : S) {
		    if (s == null) {
		        throw new IllegalArgumentException("Erreur : La liste S ne doit pas contenir null.");
		    }
		}

		
		List<Objet> sol = new ArrayList<>();

	    // On parcourt tous les objets de la liste O
	    for (Objet o : O) {
	        boolean EstDansS = false;

	        // On vérifie si l'objet o est dans S (comparaison par id, on considère que l'id est unique)
	        for (Objet s : S) {
	            if (o.getId() == s.getId()) {
	                EstDansS = true;
	                break;
	            }
	        }

	        // Si l'objet o n'est pas dans S alors on l'ajoute au résultat
	        if (!EstDansS) {
	            sol.add(o);
	        }
	    }

	    return sol;
		
	}
	
	
	/**
	 * Prend en argument une liste S d'objet et une autre liste A d'objet et va remplacer successivement les objets de S par les objets de A pour générer les voisins de S
	 * @param S Liste d'objets dont on veut déterminer les voisins
	 * @param A Liste d'objets que l'on va ajouter sucessivement et un par un à S pour obtenir un voisin
	 * @param nbVoisins Nombre de voisins que l'on souhaite générer
	 * @return une liste de voisin de S
	 */
	public List<Voisin> CreationListeVoisins(List<Objet> S, List<Objet> A, int nbVoisins, int [] budgets) {
		
		// Validation des arguments
	    if (S == null) {
	        throw new IllegalArgumentException("Erreur : La liste S ne doit pas être null.");
	    }
	    if (A == null) {
	        throw new IllegalArgumentException("Erreur : La liste A ne doit pas être null.");
	    }
	    if (budgets == null) {
	        throw new IllegalArgumentException("Erreur : Le tableau budgets ne doit pas être null.");
	    }
	    if (nbVoisins < -1) {
	        throw new IllegalArgumentException("Erreur : nbVoisins doit être > 0, égal à 0, ou égal à -1 (tous les voisins).");
	    }

	    for (Objet o : S) {
	        if (o == null) {
	            throw new IllegalArgumentException("Erreur : La liste S ne doit pas contenir null.");
	        }
	    }
	    for (Objet o : A) {
	        if (o == null) {
	            throw new IllegalArgumentException("Erreur : La liste A ne doit pas contenir null.");
	        }
	    }

	    // Cas où S est vide : aucun voisin possible (pas d'élément à remplacer)
	    if (S.isEmpty()) {
	        return new ArrayList<>();
	    }

		
		List<Voisin> listeVoisin = new ArrayList<>();
		

		// On ajoute des voisins dans listeVoisin tant qu'on a pas trouvé nbVoisins voisins valides
		
		if (nbVoisins>0) {
			
			for (int i=0; i < S.size() && listeVoisin.size() < nbVoisins; i++) {
				 
			        for (int j=0; j < A.size() && listeVoisin.size() < nbVoisins; j++) {
			            
			        	// Copie de S pour ne pas modifier directement la solution initiale
			        	List<Objet> voisinNew = new ArrayList<>(S);
			        	
			        	// On remplace le i-ème objet de S par le j-ième objet de A
			        	voisinNew.set(i,A.get(j));
			        	
			        	Voisin v = new Voisin(voisinNew);
			        	
			        	if (v.estRecevable(budgets)) {
			        		listeVoisin.add(v);
			        	}
			        	
			        }
	
			        
			    }
		}
		
		// Cas où on génère l'ensemble des voisins
		else if (nbVoisins == -1) {
			
			for (int i=0; i < S.size(); i++) {
				 
		        for (int j=0; j < A.size(); j++) {
		            
		        	// Copie de S pour ne pas modifier directement la solution initiale
		        	List<Objet> voisinNew = new ArrayList<>(S);
		        	
		        	// On remplace le i-ème objet de S par le j-ième objet de A
		        	voisinNew.set(i,A.get(j));
		        	
		        	Voisin v = new Voisin(voisinNew);
		        	
		        	if (v.estRecevable(budgets)) {
		        		listeVoisin.add(v);
		        	}
		        	
		        }  
		    }
			
			
		}
		
		 return listeVoisin;
		 
	}
	
	
	/**
	 * Renvoie la solution optimale parmis tous les voisins de la liste d'objets S passé en argument
	 * @param S solution initiale
	 * @param O liste d'objets dont on dispose au départ
	 * @param budgets
	 * @return nouvelle solution optimale sous forme de sac, obtenue par la méthode de Hill Climbing
	 */
	
	public SacADos solve(List<Objet> S, List<Objet> O, int[] budgets){
		
		// Validation des arguments
	    if (S == null) {
	        throw new IllegalArgumentException("Erreur : La solution initiale S ne doit pas être null.");
	    }
	    if (O == null) {
	        throw new IllegalArgumentException("Erreur : La liste totale O ne doit pas être null.");
	    }
	    if (budgets == null) {
	        throw new IllegalArgumentException("Erreur : Le tableau budgets ne doit pas être null.");
	    }
	   
	    if (budgets.length == 0) {
	        throw new IllegalArgumentException("Erreur : Le tableau budgets ne doit pas être vide.");
	    }
	    for (int b : budgets) {
	        if (b < 0) {
	            throw new IllegalArgumentException("Erreur : Un budget ne peut pas être négatif.");
	        }
	    }

	    // On empêche les éléments null dans les listes
	    for (Objet o : S) {
	        if (o == null) {
	            throw new IllegalArgumentException("Erreur : La liste S ne doit pas contenir null.");
	        }
	    }
	    for (Objet o : O) {
	        if (o == null) {
	            throw new IllegalArgumentException("Erreur : La liste O ne doit pas contenir null.");
	        }
	    }

	    // On vérifie que S est inclus dans O 
	    for (Objet sObj : S) {
	        boolean present = false;
	        for (Objet oObj : O) {
	            if (sObj.getId() == oObj.getId()) {
	                present = true;
	                break;
	            }
	        }
	        if (!present) {
	            throw new IllegalArgumentException("Erreur : S contient un objet (id=" + sObj.getId() + ") qui n'est pas dans O.");
	        }
	    }
		
		List<Objet> solution = new ArrayList<>(S);
		
		int nbIterationMax = 10; // Permet de faire en sorte que la boucle ne soit pas infinie
		int iterations = 0;
		boolean amelioration = true;
		
		while (amelioration && iterations < nbIterationMax) {
		
			List<Objet> A = Difference(O, solution);
			
			// Copie de S 
			List<Objet> S_prime = new ArrayList<>(solution);
			
			// On initialise à -1 pour indique à la méthode CreationListeVoisins qu'on souhaite générer tous les voisins de S et pas seulement un nombre limité
			int nbVoisins = -1; 
			
			
			List<Voisin> listeVoisins = CreationListeVoisins(S_prime,A,nbVoisins, budgets);
			
			if (listeVoisins.isEmpty()) {
				break;
			}
			
			// Calcul de l'objectif (somme des utilités de tous les objets de la liste) pour chaque voisin avec la méthode public int ObjectifVoisin() de la classe Voisin
			 Voisin voisinSolution = new Voisin(solution);
	         int objectifSolution = voisinSolution.ObjectifVoisin();
	         
	         Voisin meilleurVoisin = listeVoisins.get(0);
	         int meilleurObjectif = meilleurVoisin.ObjectifVoisin();
			
	         for (Voisin v : listeVoisins) {
	                int objVoisin = v.ObjectifVoisin();

	                if (objVoisin > meilleurObjectif) {
	                    meilleurVoisin = v;
	                    meilleurObjectif = objVoisin;
	                }
	            }
			
			// Choix du meilleur Voisin en fonction du meilleur objectif 
	         if (meilleurObjectif >= objectifSolution) {
	                // On améliore la solution
	                solution = new ArrayList<>(meilleurVoisin.getVoisin());
	                iterations++;
	            } else {
	                // Si on n'a pas d'amélioration, on s'arrête
	                amelioration = false;
	            }
		
		}
		
		SacADos sacSolution = new SacADos(budgets.length,budgets,solution);
		
		return sacSolution;
		
	}
	
	
	/**
	 * Renvoie la solution optimale parmis un nombre fixé voisins (généré aléatoirement) de la liste d'objet S (solution initiale) passé en argument
	 * @param S solution initiale
	 * @param O liste d'objets dont on dispose au départ
	 * @param budgets
	 * @return nouvelle solution optimale sous forme de sac, obtenue par la méthode de Hill Climbing
	 */
	public SacADos solveAlea(List<Objet> S, List<Objet> O, int[] budgets){

		// Validation des arguments
	    if (S == null) {
	        throw new IllegalArgumentException("Erreur : La solution initiale S ne doit pas être null.");
	    }
	    if (O == null) {
	        throw new IllegalArgumentException("Erreur : La liste totale O ne doit pas être null.");
	    }
	    if (budgets == null) {
	        throw new IllegalArgumentException("Erreur : Le tableau budgets ne doit pas être null.");
	    }
	    if (budgets.length == 0) {
	        throw new IllegalArgumentException("Erreur : Le tableau budgets ne doit pas être vide.");
	    }
	    for (int b : budgets) {
	        if (b < 0) {
	            throw new IllegalArgumentException("Erreur : Un budget ne peut pas être négatif.");
	        }
	    }

	    // On empêche les éléments null dans les listes
	    for (Objet o : S) {
	        if (o == null) {
	            throw new IllegalArgumentException("Erreur : La liste S ne doit pas contenir null.");
	        }
	    }
	    for (Objet o : O) {
	        if (o == null) {
	            throw new IllegalArgumentException("Erreur : La liste O ne doit pas contenir null.");
	        }
	    }

	    // On vérifie que S est inclus dans O 
	    for (Objet sObj : S) {
	        boolean present = false;
	        for (Objet oObj : O) {
	            if (sObj.getId() == oObj.getId()) {
	                present = true;
	                break;
	            }
	        }
	        if (!present) {
	            throw new IllegalArgumentException("Erreur : S contient un objet (id=" + sObj.getId() + ") qui n'est pas dans O.");
	        }
	    }
		
		
		
		List<Objet> solution = new ArrayList<>(S);
		
		int nbIterationMax = 10; 
		int iterations = 0;
		boolean amelioration = true;
		
		while (amelioration && iterations < nbIterationMax) {
		
			List<Objet> A = Difference(O, solution);
			
			// Copie de S 
			List<Objet> S_prime = new ArrayList<>(solution);
	
			// Permutation des éléments de S de façon aléatoire
			Collections.shuffle(S_prime);
			
			// Permutation des éléments de S de façon aléatoire
			Collections.shuffle(A);
			
			int nbVoisins = 10;
			
			List<Voisin> listeVoisins = CreationListeVoisins(S_prime,A,nbVoisins, budgets);
			
			if (listeVoisins.isEmpty()) {
				break;
			}
			
			// Calcul de l'objectif pour chaque voisin avec la méthode public int ObjectifVoisin() de la classe Voisin
			
			 Voisin voisinSolution = new Voisin(solution);
	         int objectifSolution = voisinSolution.ObjectifVoisin();
	         
	         Voisin meilleurVoisin = listeVoisins.get(0);
	         int meilleurObjectif = meilleurVoisin.ObjectifVoisin();
			
	      // Choix du meilleur Voisin en fonction du meilleur objectif 
	         for (Voisin v : listeVoisins) {
	                int objVoisin = v.ObjectifVoisin();

	                if (objVoisin > meilleurObjectif) {
	                    meilleurVoisin = v;
	                    meilleurObjectif = objVoisin;
	                }
	            }
			
			
			// On choisit le meilleur voisin de listeVoisin puis on le compare à solution initiale / courante
		
	         if (meilleurObjectif >= objectifSolution) {
	                // On améliore la solution
	                solution = new ArrayList<>(meilleurVoisin.getVoisin());
	                iterations++;
	            } else {
	                // Si on n'a pas d'amélioration, on s'arrête
	                amelioration = false;
	            }
		
		}
		
		SacADos sacSolution = new SacADos(budgets.length,budgets,solution);
		
		return sacSolution;
		
	}
}
