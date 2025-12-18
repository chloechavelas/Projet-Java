package Main;

import java.util.Scanner;

public class Menu {
	
	public int menuOrigineDonnees() {
		System.out.println("**Choix de l'origine des données saisies**\n");
		System.out.println("1-Via l'equipe municipale\n");
		System.out.println("2-Par lecture de fichier\n");
		Scanner sc= new Scanner(System.in);
		return sc.nextInt();
	}

	
	public int TypesContraintes() {
		System.out.println("**Choix du type de contraintes**\n");
		System.out.println("1-Budgets par type d'impact(economique/environmental/social) \n");
		System.out.println("2-Budgets par secteur(Sport/Santé/Education");
		Scanner sc = new Scanner(System.in);
		return sc.nextInt();
	}
	
	
	public int choixSolver() {
		//choix methode de resolution
		System.out.println("**Choix methode de résolution**\n");
		System.out.println("1-Methode gloutonne par Ajout\n");
		System.out.println("2-Methode gloutonne par Retrait\n");
		Scanner sc = new Scanner(System.in);
		return sc.nextInt();
	}
	


	
}
