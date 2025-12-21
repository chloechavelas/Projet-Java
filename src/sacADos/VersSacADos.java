package sacADos;

import equipe.Projet;
import java.io.File;// donne accès à la classe File qui permet de représenter un fichier
import java.io.FileNotFoundException;// donne accès au type d'erreur FileNotFoundException
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;//Permet d'utiliser la classe Scanner qui se trouve dans le package java.util

/**
 * @author Lydia Chloe Zein
**/

/**
 * Classe permettant de transformer les projets ou les données issues d’un fichier en objets utilisables par les algorithmes de résolution. 
 */

public class VersSacADos {
	
	/**
	 * Permet de convertir un objet en projet via ses 3 différents coût
	 * @param P : projet que l'on souhaite convertir
	 * @return O : objet associé au projet
	 */
	public Objet ProjetVersObjet(Projet P){
		
		if (P == null) {
	        throw new IllegalArgumentException("Projet null");
	    }
			
		int utiliteP = P.getBenefice() ; 
		int[] coutsP = {P.getCoutEco(), P.getCoutEnvironnement(), P.getCoutSocial()};
			
		Objet O = new Objet(utiliteP,coutsP); 
			
		return O;
	}
	
	
	/**
	 * méthode qui prend en argument une liste de projet et tableau budgets (verif type) -> renvoie l'élément de type SacADos correspondant
	 * On appelle ProjetVersObjet sur chaque projet de la liste et on ajoute l'objet sortant à la liste P de projet
	 * dimension = taille liste
	 * @param projets liste de projets que l'on souhaite convertir en SacADos
	 * @param budgets liste de budgets que l'on souhaite associé au SacADos correspondant à la liste de projets
	 * @return
	 */
	public SacADos ProjetVersSacADos(ArrayList<Projet> projets, int[] budgets){ 
		
				if (projets == null) {
			        throw new IllegalArgumentException("Liste de projets null");
			    }
			    if (budgets == null) {
			        throw new IllegalArgumentException("Budgets null");
			    }
		
		ArrayList<Objet> listeProjetO = new ArrayList<>();
			
		for (Projet P : projets) {
			
			if (P == null) {
	            throw new IllegalArgumentException("Projet null dans la liste");
	        }
				
			Objet O = ProjetVersObjet(P);
			listeProjetO.add(O);
				
		}
			
		int dimension = budgets.length;
		SacADos S = new SacADos(dimension,budgets,listeProjetO);
		return S;
			
	}
	
	
	/**
	* Transforme un projet en objet du sac à dos.
	* Chaque projet consomme uniquement le budget de son secteur.
	*
	* @param P          projet métier
	* @param nbSecteurs nombre de secteurs (nombre de contraintes)
	* @return           objet du sac à dos
	*/
	public Objet ProjetVersObjetSecteur(Projet P, int nbSecteurs) {
		if (P == null) {
	        throw new IllegalArgumentException("Projet null");
	    }
		// Utilité : bénéfice du projet
	   int utilite = P.getBenefice();
	   // Tableau des coûts : un par secteur
	   int[] couts = new int[nbSecteurs];
	   // Indice du secteur pour pouvoir accéder au coût économique correspondant (le secteur est représenté par une énumération)
	   int indiceSecteur = P.getSecteur().ordinal();
	   // Le projet consomme uniquement le budget de son secteur
	   couts[indiceSecteur] = P.getCoutEco();
	   return new Objet(utilite, couts);
	}
	
	/**
	* Construit le sac à dos multi-contraintes à partir d'une liste de projets et des budgets sectoriels.
	* @param projets liste des projets municipaux
	* @param budgets budgets par secteur
	* @return        sac à dos associé à la liste de projets
	*/
	public SacADos ProjetVersSacADosSecteur(ArrayList<Projet> projets, int[] budgets) {
		
		if (projets == null) {
			throw new IllegalArgumentException("Liste de projets null");
		}
		if (budgets == null) {
			throw new IllegalArgumentException("Budgets null");
		}
		
		
	   // Liste des objets du sac à dos correspondant aux projets
	   ArrayList<Objet> listeObjets = new ArrayList<>();
	   
	   // Nombre de contraintes = nombre de secteurs
	   int nbSecteurs = budgets.length;
	   
	   // Transformation de chaque projet en objet du sac à dos
	   for (Projet P : projets) {
		   if (P == null) {
	            throw new IllegalArgumentException("Projet null dans la liste");
	        }
		   listeObjets.add(ProjetVersObjetSecteur(P, nbSecteurs));
	   }
	   
	   // Dimension du sac à dos = nombre d'objets (donc nombre de projets)
	   int dimension = budgets.length;
	   return new SacADos(dimension, budgets, listeObjets);
	}

	
	/**
	 * 	Permet de lire un fichier respectant une certaine typologie et de construire un sac à dos avec les données lues
	 * @param fichier dont on souhaite extraire les données et construire le sac correspondant
	 * @return S le sac à dos que l'on a construit avec les données du fichier
	 * @throws FileNotFoundException
	 */
	public SacADos FichierVersSacADos(String fichier) throws FileNotFoundException {
		
		if (fichier == null) {
	        throw new IllegalArgumentException("Erreur: Nom de fichier null");
	    }
		
		Scanner s=new Scanner(new File(fichier));
		
		int n = s.nextInt();// Nombre d'objets
		int k = s.nextInt();// Nombre de budgets
		int valopt= s.nextInt();// Valeur optimale de la solution
		
		//On lit les utilités de chaque objet
		int[] utilites = new int[n];
		for (int i=0; i<n; i++) {
			utilites[i]=s.nextInt();
		}
		
		//On lit la matrice de contraintes de taille (k*n)
		int couts [][]= new int [k][n];// Nous avons inversé k et n (dans le sujet c'est (k*n)) car dans les fichiers transmis, c'est (n*k)
		for(int i=0; i<k; i++) {// Pour chaque objet
			for(int j=0; j<n; j++) {// On lit les k coûts
				couts[i][j]=s.nextInt();
			}
		}
		
		//On lit les budgets
		int[] budgets = new int[k];
		for(int i=0; i<k; i++) {
			budgets[i]=s.nextInt();
		}
		
		s.close();
		
		//On construit la liste d'objets
		ArrayList<Objet> listeObjets = new ArrayList<>();
		for(int i=0; i<n;i++) {
			int utilite= utilites[i];
			int[] coutsParO = new int[k];
			for(int j=0; j<k; j++) {
				coutsParO[j]=couts[j][i];
			}
			listeObjets.add(new Objet(utilite,coutsParO));
		}
		
		
		// On crée le sac a dos
		int dimension=k;// La dimension correspond au nombre de budgets / coûts
		SacADos S = new SacADos(dimension, budgets, listeObjets);
		return S;
			
		
	}


	
}
