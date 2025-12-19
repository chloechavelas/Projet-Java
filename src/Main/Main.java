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

public class Main {

    // Helper : évite de dupliquer le code "choix solveur + exécution"
    private static SacADos resoudre(SacADos sac, Menu menu, Scanner sc) {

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
                boolean retourCritere = true;

                while (retourCritere) {
                    critere = menu.critereGlouton(sc);

                    if (critere == 0) return null; // retour solveur
                    if (critere == 1 || critere == 2) retourCritere = false;
                    else System.out.println("Choix invalide.");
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
                // Glouton retrait (avec ajoutSolver interne)
                int k = sac.getDimension();
                GloutonAjoutSolver ajoutSolver = new GloutonAjoutSolver(new GloutonAjoutComparator(k));
                GloutonRetraitSolver solverRetrait = new GloutonRetraitSolver(ajoutSolver);
                solution = solverRetrait.solve(sac);
                break;
            }

            default:
                return null;
        }

        return solution;
    }

    public static void main(String[] args) throws Exception {

        System.out.println("Bienvenue sur le site officiel de la mairie de Dauphine City !!\n");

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

                        if (typeContraintes == 0) break;
                        if (typeContraintes == 1 || typeContraintes == 2) retourContraintes = false;
                        else System.out.println("Choix invalide.");
                    }
                    if (typeContraintes == 0) break;

                   
                    VersSacADos convertisseur = new VersSacADos();
                    SacADos sac;

                    if (typeContraintes == 1) {
                        int[] budgets = {100, 80, 60};
                        EquipeMunicipale equipe = new EquipeMunicipale();
                        equipe.genererProjets();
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
                        int[] budgets = {50, 40, 60, 30, 70};
                        EquipeMunicipale equipe = new EquipeMunicipale();
                        equipe.genererProjetsparSecteurs();
                        ArrayList<Projet> projets = equipe.getProjets();
                        sac = convertisseur.ProjetVersSacADosSecteur(projets, budgets);
                      //Affichage des projets proposés
                        System.out.println("\n** Projets proposés par l'équipe municipale **\n");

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

                    SacADos solution = resoudre(sac, menu, sc);
                    if (solution != null) {
                        System.out.println("\n--- Résultat ---");
                        
                        System.out.println("\n--- Détail des objets sélectionnés ---");

                        int i = 1;
                        for (Objet obj : solution.getObjets()) {
                        	System.out.println("Objet " + i + " :");
                        	System.out.println("  Utilité : " + obj.getUtilite());	

                        	int[] couts = obj.getCouts();
                        	if(typeContraintes == 1) {
                        		for (int c = 0; c < couts.length; c++) {
                        			System.out.println("  Coût[" + c + "] : " + couts[c]+"\n");	
                        		}
                        	}
                        	else {
                        		System.out.println("  Coût économique :"+couts[0] + "\n");
                        	}

                        	i++;
                     }

                    }
                    break;
                }

                case 2: {
                    // ============================
                    // CAS 2 : LECTURE DE FICHIER
                    // ============================
                    System.out.println(">> Origine choisie : Lecture de fichier");

                    System.out.print("Nom/chemin du fichier : ");
                    sc.nextLine(); // nettoie le \n laissé par nextInt()
                    String fichier = sc.nextLine();

                    VersSacADos convertisseur = new VersSacADos();
                    SacADos sac = convertisseur.FichierVersSacADos(fichier);

                    System.out.println("Sac à dos chargé. Objets = " + sac.getObjets().size());

                    SacADos solution = resoudre(sac, menu, sc);
                    if (solution != null) {
                        System.out.println("\n--- Résultat ---");
                        System.out.println("Objets sélectionnés : " + solution.getObjets().size());
                    }
                    break;
                }

                case 0:
                    quitter = true;
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide.");
                    break;
            }

        } while (!quitter);

        sc.close();
    }
}
