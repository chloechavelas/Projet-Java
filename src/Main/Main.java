package Main;

import java.util.ArrayList;
import java.util.Scanner;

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

public class Main {

	private static void clearScreen() {
	    for (int i = 0; i < 50; i++) {
	        System.out.println();
	    }
	}

    // Helper : évite de dupliquer le code "choix solveur + exécution"
    private static SacADos resoudre(SacADos sac, Menu menu, Scanner sc, int typeContraintes) {

        // 4) Choix du solveur
        int choixSolveur = -1;
        boolean retourSolveur = true;

        while (retourSolveur) {
            choixSolveur = menu.choixSolver(sc);

            if (choixSolveur == 0) {
                return null; // retour
            }

            if (choixSolveur == 1 || choixSolveur == 2) {
                retourSolveur = false;
            } 
            else {
                System.out.println("Choix invalide.");
            }
        }

        // 5) Exécution du solveur
        SacADos solution = null;

        switch (choixSolveur) {
            case 1: {
            	
                // Glouton ajout + choix critère
                int critere = -1;
                if(typeContraintes==2) {
            		critere=1;
            	}
                else {
                	boolean retourCritere = true;

                	while (retourCritere) {
                		critere = menu.critereGlouton(sc);

                		if (critere == 0) return null; // retour solveur
                		if (critere == 1 || critere == 2) retourCritere = false;
                		else System.out.println("Choix invalide.");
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
                // ===== Glouton RETRAIT =====
                int critere = -1;
                if(typeContraintes==2) {
            		critere=1;
            	}
                else {
                	boolean retourCritere = true;

                	while (retourCritere) {
                		critere = menu.critereGlouton(sc);

                		if (critere == 0) return null; // retour solveur
                		if (critere == 1 || critere == 2) retourCritere = false;
                		else System.out.println("Choix invalide.");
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

    public static void main(String[] args) throws Exception {

        System.out.println("BIENVENUE SUR LE SITE OFFICIEL DE LA MAIRIE DE DAUPHINE CITY");

        Scanner sc = new Scanner(System.in);
        Menu menu = new Menu();
        boolean quitter = false;

        do {
        
            int origine = menu.menuOrigineDonnees(sc);
            


            switch (origine) {

                case 1: {
                    // ============================
                    // CAS 1 : ÉQUIPE MUNICIPALE
                    // ============================
                    int typeContraintes = -1;
                    boolean retourContraintes = true;

                    while (retourContraintes) {
                    	
                        typeContraintes = menu.TypesContraintes(sc);
                        clearScreen();
                        if (typeContraintes == 0) break;
                        if (typeContraintes == 1 || typeContraintes == 2) retourContraintes = false;
                        else System.out.println("Choix invalide.");
                    }
                    if (typeContraintes == 0) break;

                   
                    VersSacADos convertisseur = new VersSacADos();
                    SacADos sac;

                    if (typeContraintes == 1) {// si on a un budget de dimension 3
                        int[] budgets = {100, 80, 60};
                        EquipeMunicipale equipe = new EquipeMunicipale();
                        equipe.genererProjets();
                        Menu.presentationEquipeMunicipale(equipe, 1);

                        ArrayList<Projet> projets = equipe.getProjets();
                        sac = convertisseur.ProjetVersSacADos(projets, budgets);
                        //Affichage des projets proposés
                        System.out.println("\n** Projets proposés par l'équipe municipale **");
              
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
                        int[] budgets = {50, 40, 60, 30, 70};// si on a un budget de dimension 5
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
                        System.out.println("\n** Résultat des Objets choisis apres la methode gloutonne. **");
                        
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
                	
                    
                    int choixHC = menu.choixHillClimbing(sc);
                    clearScreen();
                    if (choixHC == 1 || choixHC == 2) {
                        HillClimbingS hc = new HillClimbingS();

                        // S = objets de la solution gloutonne
                        // O = tous les objets du sac initial
                        // budgets = budgets du sac initial
                        SacADos solutionHC;

                        if (choixHC == 1) {
                            solutionHC = hc.solve(solution.getObjets(), sac.getObjets(), sac.getBudgets());
                        } else {
                            solutionHC = hc.solveAlea(solution.getObjets(), sac.getObjets(), sac.getBudgets());
                        }

                        System.out.println("\n--- Résultat après Hill Climbing ---");

                        int j = 1;
                        for (Objet obj : solutionHC.getObjets()) {
                            System.out.println("Objet " + j + " : utilité=" + obj.getUtilite());
                            int[] couts = obj.getCouts();
                            for (int c = 0; c < couts.length; c++) {
                                System.out.println("  coût[" + c + "]=" + couts[c]);
                            }
                            System.out.println();
                            j++;
                        }
                                         }
                    
                    int choixfinal =menu.reveniraumenuprincipal(sc);
                    if(choixfinal==0) {
                    	quitter=true;
                    	clearScreen();
                    	System.out.println("Au revoir a bientot !!");
                    }
                    break;
                }

                case 2: {
                    // ============================
                    // CAS 2 : LECTURE DE FICHIER
                    // ============================
                    System.out.println("Origine choisie : Lecture de fichier");

                    System.out.print("Nom/chemin du fichier : ");
                    sc.nextLine(); // nettoie le \n laissé par nextInt()
                    String fichier = sc.nextLine();

                    VersSacADos convertisseur = new VersSacADos();
                    SacADos sac = convertisseur.FichierVersSacADos(fichier);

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
                    break;
                }

                case 0:
                    quitter = true;
                    System.out.println("MERCI A BIENTOT !");
                    break;

                default:
                    System.out.println("Choix invalide.");
                    break;
            }
            
        } while (!quitter);

        sc.close();
    }
}
