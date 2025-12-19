package Main;

import java.util.Scanner;

import equipe.EquipeMunicipale;
import equipe.Expert;

public class Menu {
	
	
	public int menuOrigineDonnees(Scanner sc) {
		System.out.println("**********************************");
		System.out.println("**CHOIX DE L'ORIGINE DES DONNEES**\n");
		System.out.println("0-Quitter le menu principal");
		System.out.println("1-Via l'equipe municipale");
		System.out.println("2-Par lecture de fichier");
		return sc.nextInt();
	}
	
	
	public int TypesContraintes(Scanner sc) {
		System.out.println("**********************************");
		System.out.println("**CHOIX DU TYPE DE CONTRAINTES**\n");
		System.out.println("0-Retour");
		System.out.println("1-Budgets par type d'impact(economique/environmental/social)");
		System.out.println("2-Budgets par secteur(Sport/Santé/Education/Culture/AttractivitéEco");
		return sc.nextInt();
	}
	
	public static void presentationEquipeMunicipale(EquipeMunicipale equipe, int typeContraintes) {

	    System.out.println("=================================");
	    System.out.println("PRÉSENTATION DE L'ÉQUIPE MUNICIPALE");
	    System.out.println("=================================\n");

	    // Élu
	    System.out.println("Élu :");
	    System.out.println("  " + equipe.getElu());
	    System.out.println();
	    
	    // Évaluateurs
	    if(typeContraintes==1) {
	    	System.out.println("Évaluateurs :");
	    	System.out.println("  - " + equipe.getEvaluateur1());
	    	System.out.println("  - " + equipe.getEvaluateur2());
	    	System.out.println("  - " + equipe.getEvaluateur3());
	    	System.out.println();
	    }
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

	    System.out.println("\n=================================\n");
	}

	public int choixSolver(Scanner sc) {
		//choix methode de resolution
		System.out.println("**********************************");
		System.out.println("**CHOIX METHODE DE RESOLUTION**\n");
		System.out.println("0-Retour");
		System.out.println("1-Methode gloutonne par Ajout");
		System.out.println("2-Methode gloutonne par Retrait");
		return sc.nextInt();
	}
	
	public int critereGlouton(Scanner sc) {
		System.out.println("**********************************\n");
		System.out.println("**CHOIX CRITÈRE GLOUTON AJOUT**\n");
		System.out.println("0-Retour");
		System.out.println("1-Methode somme des couts");
		System.out.println("2-Methode max des couts");
		return sc.nextInt();
	}
	
	public int choixHillClimbing(Scanner sc) {
		System.out.println("**********************************");
	    System.out.println("**AMELIORATION DE LA SOLUTION**\n");
	    System.out.println("0-Ne pas utiliser Hill Climbing");
	    System.out.println("1-Appliquer Hill Climbing (tous les voisins)");
	    System.out.println("2-Appliquer Hill Climbing (voisins aléatoires)");
	    return sc.nextInt();
	}
	
	public int reveniraumenuprincipal(Scanner sc) {
		System.out.println("0-Quitter le site");
		System.out.println("1-Revenir au menu principal");
		return sc.nextInt();
	}

	
	
	
	
	


	
}
