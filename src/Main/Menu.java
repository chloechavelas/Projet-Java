package Main;

import java.util.Scanner;

import equipe.EquipeMunicipale;
import equipe.Expert;

/**
* @author Lydia Chloe Zein
**/

/**
 * La classe Menu est dédiée à l’interaction avec l’utilisateur.
 * Elle affiche les différents menus et récupère les choix effectués.
 */

public class Menu {
	/**
	 * Méthode permettant de lire un entier saisi par l’utilisateur.
	 * Elle vérifie que la saisie est bien un nombre et qu’il se situe dans l’intervalle [min, max]. Tant que la saisie est invalide, l’utilisateur est invité à recommencer.
	 * @param sc le scanner utilisé pour la saisie clavier
	 * @param min la valeur minimale autorisée
	 * @param max la valeur maximale autorisée
	 * @return un entier valide compris entre min et max
	 */
	private int lireEntier(Scanner sc, int min, int max){
	    while (true) {
	        try {
	            String s = sc.nextLine().trim();  
	            int nb=Integer.parseInt(s);//on convertit en un int 
	            if (nb < min || nb >max) {
	                System.out.println("Veuillez entrer un nombre entre " + min + " et " + max + ".");
	            } 
	            else {
	                return nb;
	            }
	        } 
	        catch (NumberFormatException e) {
	            System.out.println("Veuillez entrer un nombre valide.");
	        }
	    }
	}

	/**
	 * Affiche le menu principal permettant de choisir l’origine des données.
	 * L’utilisateur peut soit générer les données via l’équipe municipale, soit lire les données à partir d’un fichier.
	 * @param sc le scanner utilisé pour la saisie utilisateur
	 * @return le choix de l’utilisateur concernant l’origine des données
	 */
	public int menuOrigineDonnees(Scanner sc) {
		System.out.println("**********************************");
		System.out.println("**CHOIX DE L'ORIGINE DES DONNEES**\n");
		System.out.println("0-Quitter le menu principal");
		System.out.println("1-Via l'equipe municipale");
		System.out.println("2-Par lecture de fichier");
		return lireEntier(sc,0,2);
	}
	
	/**
	 * Permet à l’utilisateur de choisir le type de contraintes budgétaires.
	 * Ce choix détermine la dimension du problème, soit par type d’impact, soit par secteur d’activité.
	 * @param sc le scanner utilisé pour la saisie utilisateur
	 * @return le type de contraintes choisi ou un retour au menu précédent
	 */
	public int TypesContraintes(Scanner sc) {
		System.out.println("\n*********************************");
		System.out.println("**CHOIX DU TYPE DE CONTRAINTES**\n");
		System.out.println("0-Retour");
		System.out.println("1-Budgets par type d'impact(economique/environmental/social)");
		System.out.println("2-Budgets par secteur(Sport/Santé/Education/Culture/AttractivitéEco");
		return lireEntier(sc,0,2);
	}
	
	/**
	 * Affiche les informations principales de l’équipe municipale.
	 * La présentation varie selon le type de contraintes choisi :affichage des évaluateurs pour les impacts ou uniquement de l’évaluateur économique pour les secteurs.
	 * @param equipe l’équipe municipale à présenter
	 * @param typeContraintes le type de contraintes sélectionné
	 */
	public static void presentationEquipeMunicipale(EquipeMunicipale equipe, int typeContraintes) {
		System.out.println("\n************************************");
	    System.out.println("PRÉSENTATION DE L'ÉQUIPE MUNICIPALE\n");

	    // Élu
	    System.out.println("Élu :");
	    System.out.println("  " + equipe.getElu());
	    System.out.println();
	    
	    // Évaluateurs si jamais on a choisi budgets avec les 3 couts
	    if(typeContraintes==1) {
	    	System.out.println("Évaluateurs :");
	    	System.out.println("  - " + equipe.getEvaluateur1());
	    	System.out.println("  - " + equipe.getEvaluateur2());
	    	System.out.println("  - " + equipe.getEvaluateur3());
	    	System.out.println();
	    }
	    //sinon on affiche que l'évaluateur economique si c'est budget par secteur
	    else {
	    	System.out.println("Évaluateur économique:");
	    	System.out.println("  - " + equipe.getEvaluateur1());
	    }
	    // Experts
	    System.out.println("Experts :");
	    Expert[] experts = equipe.getListeExperts();
	    for (int i = 0; i < experts.length; i++) {
	        System.out.println("  - " + experts[i]);
	    }
	    System.out.println();

	   
	}
	
	/**
	 * Permet à l’utilisateur de choisir la méthode de résolution du problème.
	 * Il peut sélectionner une methode gloutonne par ajout ou par retrait, ou revenir au menu précédent.
	 * @param sc le scanner utilisé pour la saisie utilisateur
	 * @return le choix de la méthode de résolution
	 */
	public int choixSolver(Scanner sc) {
		//choix methode de resolution
		System.out.println("**********************************");
		System.out.println("**CHOIX METHODE DE RESOLUTION**\n");
		System.out.println("0-Retour");
		System.out.println("1-Methode gloutonne par Ajout");
		System.out.println("2-Methode gloutonne par Retrait");
		return lireEntier(sc, 0,2);
	}
	
	/**
	 * Permet de choisir le critère utilisé par la methode gloutonne par ajout.
	 * Le critère peut être basé sur la somme des coûts ou sur le coût maximal.
	 * @param sc le scanner utilisé pour la saisie utilisateur
	 * @return le critère de comparaison choisi
	 */
	public int critereGlouton(Scanner sc) {
		System.out.println("\n**********************************");
		System.out.println("**CHOIX CRITÈRE GLOUTON AJOUT**\n");
		System.out.println("0-Retour");
		System.out.println("1-Methode somme des couts");
		System.out.println("2-Methode max des couts");
		return lireEntier(sc,0,2);
	}
	
	/**
	 * Propose à l’utilisateur d’améliorer la solution gloutonne obtenue à l’aide de la méthode de Hill Climbing.
	 * L’utilisateur peut choisir de ne pas appliquer d’amélioration, ou d’utiliser une version classique ou aléatoire.
	 * @param sc le scanner utilisé pour la saisie utilisateur
	 * @return le choix concernant l’application du Hill Climbing
	 */
	public int choixHillClimbing(Scanner sc) {
		System.out.println("\n**********************************");
	    System.out.println("**AMELIORATION DE LA SOLUTION**\n");
	    System.out.println("0-Ne pas utiliser Hill Climbing");
	    System.out.println("1-Appliquer Hill Climbing (tous les voisins)");
	    System.out.println("2-Appliquer Hill Climbing (voisins aléatoires)");
	    return lireEntier(sc,0,2);
	}
	
	/**
	 * Affiche un menu de fin permettant à l’utilisateur de décider s’il souhaite quitter le programme ou revenir au menu principal.
	 * @param sc le scanner utilisé pour la saisie utilisateur
	 * @return le choix de l’utilisateur pour la suite de l’exécution
	 */
	public int reveniraumenuprincipal(Scanner sc) {
		System.out.println("\n**************************************************************************");
		System.out.println("** Fin de presentation : choisissez une des deux options pour la suite. **");
		System.out.println("0-Quitter le site");
		System.out.println("1-Revenir au menu principal");
		return lireEntier(sc,0,1);
	}

	
	
	
	
	


	
}
