package HillClimbing;

import java.util.List; // voir si tout modifier en ArrayList
import java.util.ArrayList; // voir si tout modifier en ArrayList
import sacADos.Objet;
import sacADos.SacADos;
import java.util.Collections;

// voir si dans nos méthodes de résolution, on manipule des sacs ou des listes d'objets

public class HillClimbingS {
	
	//ajouter constructeur
	
	/**
	 * 
	 * @param S
	 * @param O
	 * @return
	 */
	
	// à modifier et ajuster
	public List<Objet> Difference(List<Objet> O, List<Objet> S){
		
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
	 * @param S
	 * @param O
	 * @param nbVoisins
	 * @return une liste de voisin de S
	 */
	//voir si on considère pas plutôt O et S comme des sac à dos et donc pas besoin de mettre budgets en argument
	public List<Voisin> CreationListeVoisins(List<Objet> S, List<Objet> A, int nbVoisins, int [] budgets) {
		// création listeVoisin vide
		
		List<Voisin> listeVoisin = new ArrayList<>();
		//int lgrVoisin = listeVoisin.size();

		// on ajoute des voisins dans listeVoisin tant qu'on a pas trouvé nbVoisins voisins valides
		// voir si mettre deux while à la place pour ajouter la condition lgrVoisin <= nbVoisins
		
		if (nbVoisins>0) {
			
			for (int i=0; i < S.size() && listeVoisin.size() < nbVoisins; i++) {
				 
			        for (int j=0; j < A.size() && listeVoisin.size() < nbVoisins; j++) {
			            
			        	// copie de S pour ne pas modifier directement la solution initiale
			        	List<Objet> voisinNew = new ArrayList<>(S);
			        	
			        	// on remplace le i-ème objet de S par le j-ième objet de A
			        	voisinNew.set(i,A.get(j));
			        	
			        	Voisin v = new Voisin(voisinNew);
			        	
			        	if (v.estRecevable(budgets)) {
			        		listeVoisin.add(v);
			        	}
			        	
			        }
	
			        
			    }
		}
		
		// cas où on génère l'ensemble des voisins
		else if (nbVoisins == -1) {
			
			for (int i=0; i < S.size(); i++) {
				 
		        for (int j=0; j < A.size(); j++) {
		            
		        	// copie de S pour ne pas modifier directement la solution initiale
		        	List<Objet> voisinNew = new ArrayList<>(S);
		        	
		        	// on remplace le i-ème objet de S par le j-ième objet de A
		        	voisinNew.set(i,A.get(j));
		        	
		        	Voisin v = new Voisin(voisinNew);
		        	
		        	if (v.estRecevable(budgets)) {
		        		listeVoisin.add(v);
		        	}
		        	
		        }  
		    }
			
			
		}
		
		
		
		
		 
		 return listeVoisin;
		 
		 // if (voisin.estRecevable(budgets)) { ... }

		
		

		// double boucle qui parcourt la liste S' puis la liste A'
			
			// on génère un voisin V
			// si V est recevable on l'ajoute à la liste
			// on s'arrête dès que listeVoisins contient nbVoisins élément
		
	}
	
	
	/**
	 * 
	 * @param S
	 * @param O
	 * @param budgets
	 * @return solution optimale sous forme de sac
	 */
	
	public SacADos solve(List<Objet> S, List<Objet> O, int[] budgets){

		List<Objet> solution = new ArrayList<>(S);
		
		int nbIterationMax = 10; //voir si modif
		int iterations = 0;
		boolean amelioration = true;
		
		while (amelioration && iterations < nbIterationMax) {
		
			List<Objet> A = Difference(O, solution);
			
			// Copie de S : on sait jamais si on doit conserver la première
			List<Objet> S_prime = new ArrayList<>(solution);
	
			
			
			// 
			int nbVoisins = -1; //
			
			
			List<Voisin> listeVoisins = CreationListeVoisins(S_prime,A,nbVoisins, budgets);
			
			if (listeVoisins.isEmpty()) {
				break;
			}
			
			// calcul de l'objectif pour chaque voisin avec la méthode public int ObjectifVoisin() de la classe Voisin
			// choix du meilleur Voisin en fonction du meilleur objectif (si égalité voir si faire un choix aléatoirement ou trouver un autre critère ex sommes des coutsEnv la + petite à voir)
			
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
			
	         
	         if (meilleurObjectif >= objectifSolution) {
	                // On améliore la solution
	                solution = new ArrayList<>(meilleurVoisin.getVoisin());
	                iterations++;
	            } else {
	                // Pas d'amélioration → on s'arrête
	                amelioration = false;
	            }
		
		}
		
		SacADos sacSolution = new SacADos(budgets.length,budgets,solution);
		
		return sacSolution;
		
	}
	
	
	/**
	 * 
	 * @param S
	 * @param O
	 * @param budgets
	 * @return solution optimale sous forme de sac
	 */
	public SacADos solveAlea(List<Objet> S, List<Objet> O, int[] budgets){

		List<Objet> solution = new ArrayList<>(S);
		
		int nbIterationMax = 10; //voir si modif
		int iterations = 0;
		boolean amelioration = true;
		
		
		
		// initialisation de t=1
		
		// initialisation nbS à O : s'incrémente dès que 
		
		// création de la liste A qui comprend tous les objets de O qui ne sont pas dans la solution initiale S
		
		// initialisation variable nbVoisins de manière arbitraire ou aléatoirement entre 8 et 12 
		
		// création S' : liste S dont les objets ont été permuté aléatoirement
		
		// création A' : liste A dont les objets ont été permuté aléatoirement
		
		while (amelioration && iterations < nbIterationMax) {
		
			List<Objet> A = Difference(O, solution);
			
			// Copie de S : on sait jamais si on doit conserver la première
			List<Objet> S_prime = new ArrayList<>(solution);
	
			// Permutation (mélange aléatoire)
			Collections.shuffle(S_prime);
			
			
			Collections.shuffle(A);
			
			// voir si sélectionner un chiffre aléatoirement entre 8 et 12
			int nbVoisins = 10; //
			
			// int valeur = voisin.getObjectif();
	
			// création listeVoisin
			
			List<Voisin> listeVoisins = CreationListeVoisins(S_prime,A,nbVoisins, budgets);
			
			if (listeVoisins.isEmpty()) {
				break;
			}
			
			// calcul de l'objectif pour chaque voisin avec la méthode public int ObjectifVoisin() de la classe Voisin
			// choix du meilleur Voisin en fonction du meilleur objectif (si égalité voir si faire un choix aléatoirement ou trouver un autre critère ex sommes des coutsEnv la + petite à voir)
			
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
			
			
			// on choisit le meilleur voisin dans listeVoisin puis on le compare à solution
			
			// si l'objectif du meilleur voisin est strictement supérieur à celui de la solution courante alors la solution courante de vient le meilleur voisin et on reprend le procédé
			// initialiser un compteur au préalable pour appeler la fonction récursivement seulement un nombre limité de fois (ex:8), sinon cela va être infini
			// si ce n'est pas le cas on renvoie la solution courante
	         
	         
	         if (meilleurObjectif >= objectifSolution) {
	                // On améliore la solution
	                solution = new ArrayList<>(meilleurVoisin.getVoisin());
	                iterations++;
	            } else {
	                // Pas d'amélioration → on s'arrête
	                amelioration = false;
	            }
		
		}
		
		SacADos sacSolution = new SacADos(budgets.length,budgets,solution);
		
		return sacSolution;
		
	}
	
	
	
	
	
	

}
