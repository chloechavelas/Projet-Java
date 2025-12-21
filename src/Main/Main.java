package Main;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.io.FileNotFoundException;


import equipe.EquipeMunicipale;
import equipe.Projet;
import sacADos.Objet;
import sacADos.SacADos;
import sacADos.VersSacADos;
import solveur.glouton.GloutonAjoutComparator;
import solveur.glouton.GloutonAjoutComparator2;
import solveur.glouton.GloutonAjoutSolver;
import solveur.glouton.GloutonRetraitSolver;
import HillClimbing.HillClimbingS;
import HillClimbing.Voisin;

/**
* @author Lydia Chloe Zein
**/

/**
 * Class Main
 *  Elle permet de lancer le programme et d’effectuer les différentes étapes de son exécution.
 *  Son rôle est de coordonner les actions principales, comme la création des données, l’appel des méthodes de résolution et l’affichage des résultats.
 */


public class Main {
	/**
	 * Méthode utilitaire permettant de nettoyer l’affichage du terminal.
	 * Elle simule un "clear screen" en affichant plusieurs lignes vides
	 * afin de rendre l’interface plus lisible pour l’utilisateur.
	 */

	private static void clearScreen() {
	    for (int i = 0; i < 50; i++) {
	        System.out.println();
	    }
	}
	
	/**
	 * Génère aléatoirement des budgets pour le cas des contraintes par type d’impact
	 * (économique, environnemental et social).
	 * Les valeurs générées restent dans des bornes raisonnables afin de tester
	 * différents scénarios du problème.
	 *
	 * @return un tableau de 3 budgets correspondant aux impacts
	 */

	private static int[] budgetsAleatoiresImpacts() {
	    Random rand = new Random();

	    int eco = 300 + rand.nextInt(301);   // 300..600
	    int env = 300 + rand.nextInt(301);   
	    int soc = 300 + rand.nextInt(301);   

	    int[] budgets = new int[] { eco, env, soc };
	    return budgets;
	}

	/**
	 * Génère aléatoirement des budgets pour le cas des contraintes par secteur.
	 * Chaque secteur dispose d’un budget indépendant, généré dans une plage fixée
	 * afin de garantir des tests variés mais cohérents.
	 *
	 * @return un tableau de 5 budgets correspondant aux secteurs
	 */
	private static int[] budgetsAleatoiresSecteurs() {
	    Random rand = new Random();

	    int sport = 200 + rand.nextInt(201);    // 200..400   
	    int sante = 200 + rand.nextInt(201);       
	    int education = 200 + rand.nextInt(201);   
	    int culture = 200 + rand.nextInt(201);     
	    int attract = 200 + rand.nextInt(201);     
	    int[] budgets = new int[] { sport,sante,education,culture,attract };

	    return budgets;
	}


	/**
	 * Applique une amélioration par Hill Climbing à une solution gloutonne existante.
	 * La solution gloutonne est utilisée comme solution initiale et peut être améliorée soit par un Hill Climbing classique, soit par une version aléatoire, selon le choix de l’utilisateur.
	 * @param sac le sac à dos initial contenant tous les objets
	 * @param solution la solution gloutonne obtenue précédemment
	 * @param menu l’objet Menu permettant de récupérer les choix utilisateur
	 * @param sc le scanner pour la saisie utilisateur
	 * @param typeContraintes le type de contraintes utilisé (impacts ou secteurs)
	 * @return la solution améliorée ou la solution initiale si Hill Climbing non appliqué
	 */
	private static SacADos appliquerHillClimbing(SacADos sac, SacADos solution, Menu menu, Scanner sc, int typeContraintes) {

	    if (solution == null) {
	        System.out.println("Aucune solution gloutonne à améliorer.");
	        return null;
	    }

	    int choixHC = menu.choixHillClimbing(sc);
	    clearScreen();
	    if (choixHC != 1 && choixHC != 2) {
	        // 0 => ne pas appliquer HC
	        return solution;
	    }

	    HillClimbingS hc = new HillClimbingS();

	    // Valeur de la solution gloutonne
	    Voisin solglouton = new Voisin(solution.getObjets());
	    int valeurGloutonne = solglouton.ObjectifVoisin();

	    SacADos solutionHC;
	    if (choixHC == 1) {
	        solutionHC = hc.solve(solution.getObjets(), sac.getObjets(), sac.getBudgets());
	    } 
	    else {
	        solutionHC = hc.solveAlea(solution.getObjets(), sac.getObjets(), sac.getBudgets());
	    }
		System.out.println("\n*************************************");
	    System.out.println("** Résultat après Hill Climbing :\n**");
	    System.out.println("* Somme des utilités de la solution gloutonne(avant Hill Climbing : " + valeurGloutonne);


	    // Valeur après HC
	    Voisin voisin = new Voisin(solutionHC.getObjets());
	    int valeurClimbing = voisin.ObjectifVoisin();
	    System.out.println("* Somme des utilités après Hill Climbing : " + valeurClimbing + "\n");

	    // Affichage des objets retenus
	    System.out.println("* Résultat des Objets choisis apres Hill Climbing:");
            
        int i = 1;
        for (Objet obj : solutionHC.getObjets()) {
        	System.out.println("Objet " + i + " :");
        	System.out.println("  Utilité : " + obj.getUtilite());	

            int[] couts = obj.getCouts();
            if(typeContraintes == 1) {
            	for (int c = 0; c < couts.length; c++) {
            		System.out.println("  Coût[" + c + "] : " + couts[c]);	
            	}
            }
            else {
            	for(int j=0; j<5;j++) {
            		if(couts[j]!=0) {
            			System.out.println("  Coût économique :"+ couts[j]);
            		}
            	}
            }

            i++;
         }
	    return solutionHC;
	}

	
	/**
	 * Lance la résolution du problème du sac à dos à l’aide d’une méthode gloutonne.
	 * L’utilisateur peut choisir entre un glouton par ajout ou un glouton par retrait, ainsi que le critère de comparaison utilisé lorsque cela est nécessaire.
	 * @param sac le sac à dos à résoudre
	 * @param menu l’objet Menu pour récupérer les choix utilisateur
	 * @param sc le scanner pour la saisie utilisateur
	 * @param typeContraintes le type de contraintes choisi
	 * @return la solution obtenue ou null si retour au menu
	 */
    private static SacADos resoudre(SacADos sac, Menu menu, Scanner sc, int typeContraintes) {

       
        int choixSolveur = menu.choixSolver(sc);

        if (choixSolveur == 0) {
            return null; // retour
        }
        // ici, choixSolveur est forcément 1 ou 2


        //Exécution du solveur
        SacADos solution = null;

        switch (choixSolveur) {
            case 1: {
            	
                // Glouton ajout + choix critère
                int critere;
                if(typeContraintes==2) {
            		critere=1;
            	}
                else {
                	critere = menu.critereGlouton(sc);

                	if (critere == 0) {
                	    break; 
                	}
                	

                }
              
                int k = sac.getDimension();

                if (critere == 1) {
                    GloutonAjoutSolver solverAjout =new GloutonAjoutSolver(new GloutonAjoutComparator(k));
                    solution = solverAjout.solve(sac);
                } 
                else {
                    GloutonAjoutSolver solverAjout = new GloutonAjoutSolver(new GloutonAjoutComparator2(k));
                    solution= solverAjout.solve(sac);
                }
                break;
            }

            case 2: {
                //glouton retrait
                int critere;
                if(typeContraintes==2) {
            		critere=1;
            	}
                else {
                	critere = menu.critereGlouton(sc);

                	if (critere == 0) {
                	    break; 
                	}
                

                }
                
                int k = sac.getDimension();
                GloutonAjoutSolver ajoutSolver;

                if (critere == 1) {
                    ajoutSolver = new GloutonAjoutSolver(new GloutonAjoutComparator(k));
                } 
                else {
                    ajoutSolver = new GloutonAjoutSolver(new GloutonAjoutComparator2(k));
                }

                GloutonRetraitSolver solverRetrait =new GloutonRetraitSolver(ajoutSolver);
                solution = solverRetrait.solve(sac);
                break;
            }


            default:
                return null;
        }

        return solution;
    }

    /**
     * Cette méthode gère le déroulement global de l’application : affichage des menus, création des données, appel des algorithmes de résolution et affichage des résultats.
     * Elle permet à l’utilisateur de configurer le problème étape par étape et d’exécuter les différentes méthodes de résolution.
     * @param args arguments de la ligne de commande 
     */

    public static void main(String[] args){

        System.out.println("BIENVENUE SUR LE SITE OFFICIEL DE LA MAIRIE DE DAUPHINE CITY\n");

       

        try(Scanner sc = new Scanner(System.in);) {
        	Menu menu = new Menu();
            boolean quitter = false;
        	do {
        
        		int origine = menu.menuOrigineDonnees(sc);
            


        		switch (origine) {

        			case 1: {
        				
        				int typeContraintes = menu.TypesContraintes(sc);
        				clearScreen();

        				if (typeContraintes == 0) {
        				    break; // retour menu principal
        				}
        				// ici typeContraintes est forcément 1 ou 2

                   
        				VersSacADos convertisseur = new VersSacADos();
        				SacADos sac;

        				if (typeContraintes == 1) {// si on a un budget de dimension 3
        					int[] budgets = budgetsAleatoiresImpacts();
        					System.out.println("**************************************************");

        					System.out.println("* Budgets aléatoires(éco/env/social) :"+ budgets[0] + ", " + budgets[1] + ", " + budgets[2]);

        					EquipeMunicipale equipe = new EquipeMunicipale();
        					equipe.genererProjets();
        					Menu.presentationEquipeMunicipale(equipe, 1);

        					ArrayList<Projet> projets = equipe.getProjets();
        					sac = convertisseur.ProjetVersSacADos(projets, budgets);
        					//Affichage des projets proposés
        					System.out.println("\n**********************************************");
        					System.out.println("** Projets proposés par l'équipe municipale **");
              
        					int i = 1;
        					for (Projet p : projets) {
        						System.out.println("Projet " + i + " :");
        						System.out.println("  Secteur : " + p.getSecteur());
        						System.out.println("  Bénéfice : " + p.getBenefice());
                            	System.out.println("  Coût économique : " + p.getCoutEco());
                            	System.out.println("  Coût social : " + p.getCoutSocial());
                            	System.out.println("  Coût environnemental : " + p.getCoutEnvironnement());
                            	System.out.println();
                            	i++;
        					}
        				}
        				else {
        					int[] budgets = budgetsAleatoiresSecteurs();
        					System.out.println("**********************************************************");
        					System.out.println("* Budgets aléatoires(5 secteurs) :"+ budgets[0] + ", " + budgets[1] + ", " + budgets[2] + ", " + budgets[3] + ", " + budgets[4]);

        					EquipeMunicipale equipe = new EquipeMunicipale();
        					equipe.genererProjetsparSecteurs();
        					Menu.presentationEquipeMunicipale(equipe, 2);
                        
        					ArrayList<Projet> projets = equipe.getProjets();
        					sac = convertisseur.ProjetVersSacADosSecteur(projets, budgets);
        					//Affichage des projets proposés
        					System.out.println("\n** Projets proposés par l'équipe municipale **");

        					int i = 1;
        					for (Projet p : projets) {
        						System.out.println("Projet " + i + " :");
        						System.out.println("  Secteur : " + p.getSecteur());
        						System.out.println("  Bénéfice : " + p.getBenefice());
        						System.out.println("  Coût économique : " + p.getCoutEco());
        						System.out.println();
        						i++;
        					}
        				}

        				System.out.println("Notre sac a dos est prêt, notre equipe municipale a proposé :" + sac.getObjets().size()+" projets.\n");

        				SacADos solution = resoudre(sac, menu, sc, typeContraintes);
        				if (solution != null) {
        					System.out.println("***************************************************************");
                    		System.out.println("** Résultat des Objets choisis apres la methode gloutonne. **");
                        
                    		int i = 1;
                    		for (Objet obj : solution.getObjets()) {
                    			System.out.println("Objet " + i + " :");
                    			System.out.println("  Utilité : " + obj.getUtilite());	

                    			int[] couts = obj.getCouts();
                        		if(typeContraintes == 1) {
                        			for (int c = 0; c < couts.length; c++) {
                        				System.out.println("  Coût[" + c + "] : " + couts[c]);	
                        			}
                        		}
                        		else {
                        			for(int j=0; j<5;j++) {
                        				if(couts[j]!=0) {
                        					System.out.println("  Coût économique :"+ couts[j]);
                        				}
                        			}
                        		}

                        		i++;
                    		}

                    }
                	
                    
        				solution = appliquerHillClimbing(sac, solution, menu, sc, typeContraintes);
                    
                    
        				int choixfinal =menu.reveniraumenuprincipal(sc);
        				if(choixfinal==0) {
        					quitter=true;
        					clearScreen();
        					System.out.println("\n*******************");
            				System.out.println("MERCI A BIENTOT !");
        				}
        				break;
        			}

        			case 2: {
        				
        				//lecture de fichier
        				System.out.println("Origine choisie : Lecture de fichier");

        				System.out.print("Nom/chemin du fichier : ");
                   
        				String fichier = sc.nextLine();

        				VersSacADos convertisseur = new VersSacADos();
    					SacADos sac = null;

        				try {
        					sac = convertisseur.FichierVersSacADos(fichier);
        				} 
        				catch (FileNotFoundException e) {
        				    System.out.println("Erreur : fichier introuvable.");
        				    break;
        				} 
        				catch (RuntimeException e) {
        				    System.out.println("Erreur : format du fichier incorrect.");
        				    break;
        				}

        				if (sac != null) {
        					System.out.println("***************************************************************");
        					System.out.println("\n** Liste d'objets lu dans le fichier **");
                        
        					int i = 1;
        					for (Objet obj : sac.getObjets()) {
        						System.out.println("Objet " + i + " :");
        						System.out.println("  Utilité : " + obj.getUtilite());	

        						int[] couts = obj.getCouts();
                        	
        						for (int c = 0; c < couts.length; c++) {
        							System.out.println("  Coût[" + c + "] : " + couts[c]);	
        						}
        						i++;
        					}

                        	
        				}
        				System.out.println("Notre sac a dos est prêt, le fichier a proposé :" + sac.getObjets().size()+" objets.\n");

        				SacADos solution = resoudre(sac, menu, sc, 1);
        				if (solution != null) {
                    		System.out.println("***************************************************************");
                    		System.out.println("\n** Résultat des Objets choisis apres la methode gloutonne. **");
                        
                    		int i = 1;
                    		for (Objet obj : solution.getObjets()) {
                    			System.out.println("Objet " + i + " :");
                    			System.out.println("  Utilité : " + obj.getUtilite());	

                    			int[] couts = obj.getCouts();
                        	
                    			for (int c = 0; c < couts.length; c++) {
                    				System.out.println("  Coût[" + c + "] : " + couts[c]);	
                    			}
                    			i++;
                    		}
                     
                        	
        				}
                    
        				solution = appliquerHillClimbing(sac, solution, menu, sc,1);

        				break;
        			}

        			case 0:
        				quitter = true;
        				clearScreen();
        				System.out.println("\n*******************");
        				System.out.println("MERCI A BIENTOT !");
        				break;

        			default:
        				
        				break;
        		}
            
        	} while (!quitter);
        }
        catch (Exception e) {
            System.out.println("Une erreur inattendue est survenue.");
        }
    }
}
