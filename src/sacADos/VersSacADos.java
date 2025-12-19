package sacADos;

import equipe.Projet;
import java.io.File;// donne accès à la classe File qui permet de représenter un fichier
import java.io.FileNotFoundException;// donne acces au type d'erreur FileNotFoundException
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;//je veux utiliser la classe Scanner qui se trouve dans le package java.util


public class VersSacADos {
	// budget représente 3 types de coûts
	
	//méthode qui prend en argument un projet et qui crée l'objet correspondant
	public Objet ProjetVersObjet(Projet P){
			
		int utiliteP = P.getBenefice() ; // voir si mettre autre chose pour utilité
		int[] coutsP = {P.getCoutEco(), P.getCoutEnvironnement(), P.getCoutSocial()}; // voir si modifier ordre coût
			
		Objet O = new Objet(utiliteP,coutsP); // voir si ajouter id
			
		return O;
	}
	// méthode qui prend en argument une liste de projet et tableau budgets (verif type) -> renvoie l'élément de type SacADos correspondant
	// on appelle ProjetVersObjet sur chaque projet de la liste et on ajoute l'objet sortant à la liste P de projet
	// dimension = taille liste
	//
	public SacADos ProjetVersSacADos(ArrayList<Projet> projets, int[] budgets){ // voir si garder array list + lien entre attrbut projet et equipemunicipale
		//chloe:jai enleve 3 dans largument int[3] budgets et ca a marche
		ArrayList<Objet> listeProjetO = new ArrayList<>();
			
		//for (int i = 0; i < projets.size(); i++) {
		//Projet p = projets.get(i);
	    //Objet o = PVO(p);
		//listeProjetO.add(o);
		//}
			
		for (Projet P : projets) {
				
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
	   // Utilité = bénéfice du projet
	   int utilite = P.getBenefice();
	   // Tableau des coûts : un par secteur
	   int[] couts = new int[nbSecteurs];
	   // Indice du secteur pour pouvoir accéder au coût économique correspondant
	   // (le secteur est représenté par une énumération)
	   int indiceSecteur = P.getSecteur().ordinal();
	   // Le projet consomme uniquement le budget de son secteur
	   couts[indiceSecteur] = P.getCoutEco();
	   return new Objet(utilite, couts);
	}
	
	/**
	* Construit le sac à dos multi-contraintes à partir
	* d'une liste de projets et des budgets sectoriels.
	*
	* @param projets liste des projets municipaux
	* @param budgets budgets par secteur
	* @return        sac à dos prêt à être résolu
	*/
	public SacADos ProjetVersSacADosSecteur(ArrayList<Projet> projets, int[] budgets) {
		
	   // Liste des objets du sac à dos correspondant aux projets
	   ArrayList<Objet> listeObjets = new ArrayList<>();
	   
	   // Nombre de contraintes = nombre de secteurs
	   int nbSecteurs = budgets.length;
	   
	   // Transformation de chaque projet en objet du sac à dos
	   for (Projet P : projets) {
	       listeObjets.add(ProjetVersObjetSecteur(P, nbSecteurs));
	   }
	   
	   // Dimension du sac à dos = nombre d'objets (donc nombre de projets)
	   int dimension = budgets.length;
	   return new SacADos(dimension, budgets, listeObjets);
	}

	
		
	public SacADos FichierVersSacADos(String fichier) throws FileNotFoundException {
		Scanner s=new Scanner(new File(fichier));
		
		int n = s.nextInt();//nb d'objets
		int k = s.nextInt();//nb de budgets
		int valopt= s.nextInt();// valeur optimale de la solution
		
		//pour lire les utilités de chaque objet
		int[] utilites = new int[n];
		for (int i=0; i<n; i++) {
			utilites[i]=s.nextInt();
		}
		
		//lire la matrice de contraintes de taille (k*n)
		int couts [][]= new int [k][n];// a voir si inverser k et n parce que dans le sujet c'est (k*n) mais dans les fichiers c (n*k)
		for(int i=0; i<k; i++) {//pour chaque objet
			for(int j=0; j<n; j++) {//lire les k couts
				couts[i][j]=s.nextInt();
			}
		}
		
		//lire les budgets
		int[] budgets = new int[k];
		for(int i=0; i<k; i++) {
			budgets[i]=s.nextInt();
		}
		
		s.close();
		
		//construit la liste d'objets
		ArrayList<Objet> listeObjets = new ArrayList<>();
		for(int i=0; i<n;i++) {
			int utilite= utilites[i];
			int[] coutsParO = new int[k];
			for(int j=0; j<k; j++) {
				coutsParO[j]=couts[j][i];
			}
			listeObjets.add(new Objet(utilite,coutsParO));
		}
		
		
		//on cree le sac a dos
		int dimension=k;//pour moi la dimension c'est le nombre de couts et dans la methode au dessus c t le nombre d'objets donc voir lequel c'est des deux 
		SacADos S = new SacADos(dimension, budgets, listeObjets);
		return S;
			
		
	}


	
}
