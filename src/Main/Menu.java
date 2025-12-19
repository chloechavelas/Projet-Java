package Main;

import java.util.Scanner;

public class Menu {
	
	public int menuOrigineDonnees(Scanner sc) {
		System.out.println("**Choix de l'origine des données saisies**\n");
		System.out.println("0-Quitter le menu principal\n");
		System.out.println("1-Via l'equipe municipale\n");
		System.out.println("2-Par lecture de fichier\n");
		return sc.nextInt();
	}

	
	public int TypesContraintes(Scanner sc) {
		System.out.println("**Choix du type de contraintes**\n");
		System.out.println("0-Retour\n");
		System.out.println("1-Budgets par type d'impact(economique/environmental/social) \n");
		System.out.println("2-Budgets par secteur(Sport/Santé/Education/Culture/AttractivitéEco\n");
		return sc.nextInt();
	}
	
	
	public int choixSolver(Scanner sc) {
		//choix methode de resolution
		System.out.println("**Choix methode de résolution**\n");
		System.out.println("0-Retour");
		System.out.println("1-Methode gloutonne par Ajout\n");
		System.out.println("2-Methode gloutonne par Retrait\n");
		return sc.nextInt();
	}
	
	public int critereGlouton(Scanner sc) {
		System.out.println("**Choix critère de glouton ajout**\n");
		System.out.println("0-Retour");
		System.out.println("1-Methode somme des couts\n");
		System.out.println("2-Methode max des couts\n");
		return sc.nextInt();
	}
	
	
	
	
	
	


	
}
