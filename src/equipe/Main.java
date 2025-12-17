package equipe;

import java.util.ArrayList;
import java.util.List;

import equipe.Elu;
import equipe.EquipeMunicipale;
import equipe.Evaluateur;
import equipe.Expert;
import equipe.Projet;
import equipe.Secteur;
import sacADos.Objet;
import solveur.glouton.GloutonAjoutComparator;
import solveur.glouton.GloutonAjoutSolver;
import solveur.glouton.GloutonRetraitSolver;
import sacADos.SacADos;

public class Main {

    public static void main(String[] args) {

    // 1) Création de l'équipe municipale (juste pour montrer que le package equipe fonctionne)
        Evaluateur evaluEco = new Evaluateur("Chavelas", "Chloe", 30);
        Evaluateur evaluSoc = new Evaluateur("Pinabel", "Tom", 32);
        Evaluateur evaluEnv = new Evaluateur("Hallioua", "Tana", 28);

        Elu elu = new Elu("Makhloufi", "Lydia", 45);

        Expert exp1 = new Expert("Miled", "Zein", 50, new Secteur[]{Secteur.Sport, Secteur.Sante} );
        Expert exp2 = new Expert("Sellam", "Hanna", 40, new Secteur[]{Secteur.Education, Secteur.Culture} );
        Expert[] experts = {exp1, exp2};

        EquipeMunicipale equipe = new EquipeMunicipale( evaluEco, evaluSoc, evaluEnv, elu, experts);

        System.out.println(" *** ÉQUIPE MUNICIPALE DE DAUPHINE CITY ***");
        System.out.println("Évaluateurs : ");        
        System.out.println("  * " + evaluEco);
        System.out.println("  * " + evaluSoc);
        System.out.println("  * " + evaluEnv); 
        System.out.println(elu);
        System.out.println("Experts : ");
        for (Expert e : experts) {
            System.out.println("  * " + e);
        }

        
        
    // 2) Quelques projets (ils ne servent ici que d'exemple d'affichage)
        System.out.println("\n\n*** PROJETS PROPOSÉS ***\n");
        
        //Projet(Titre, description, benefice, cout social, cout économique, cout environnemental)
        Projet p1 = new Projet("Terrains de Padel dans Dauphine", "Construction de 2 terrains de padel en accès public, avec réservation en ligne et créneaux dédiés aux écoles et associations locales.", Secteur.Sport, 40, 25, 10, 5);
        Projet p2 = new Projet("Unité Mobile de Dépistage", "Camionnette équipée pour faire des tests de base (tension, diabète).", Secteur.Sante, 35, 18, 4, 6);
        Projet p3 = new Projet("Concert de fin d'année", "Événement musical rassemblant plusieurs milliers de personnes, avec grande scène, feux d’artifice et animations nocturnes.", Secteur.Culture, 50, 28, 9, 18); //cout social assez élevé car nuisances sonores, foule, circulation...

        List<Projet> projets = new ArrayList<>();
        projets.add(p1);
        projets.add(p2);
        projets.add(p3);

        for (Projet p : projets) {
            System.out.println(p);
        }
        

        
    // 3) OBJETS DU SAC À DOS
        // On choisit exprès ces utilités / coûts pour que :
        //  - Glouton AJOUT  choisisse l'objet 1
        //  - Glouton RETRAIT choisisse l'objet 3
        List<Objet> objets = new ArrayList<>();
        
        //Objet(utilité, liste de couts :[eco, env, soc])
        // id 0
        Objet o1 = new Objet( 10, new int[]{4, 2, 4} );
        
        // id 1
        Objet o2 = new Objet(10, new int[]{4, 3, 3});
        
        // id 2
        Objet o3 = new Objet(8, new int[]{3, 4, 3});
        		
        // id 3
        Objet o4 = new Objet(8, new int[]{4, 4, 2});


        objets.add(o1);
        objets.add(o2);
        objets.add(o3);
        objets.add(o4);


        System.out.println("\n\n*** OBJETS DU SAC À DOS ***");
        for (Objet o : objets) {
            o.afficherObjet();
        }

       
        
    // 4) Budgets CHOISIS POUR QUE LES DEUX MÉTHODES DONNENT DES SOLUTIONS DIFFÉRENTES
        int[] budgets = {7, 6, 4}; // [eco, env, soc]
        System.out.println("\nBudgets [eco, env, soc] = ["
                + budgets[0] + ", " + budgets[1] + ", " + budgets[2] + "]");

    // 5) Glouton par AJOUT
        GloutonAjoutComparator compAjout = new GloutonAjoutComparator(3);
        GloutonAjoutSolver ajoutSolver = new GloutonAjoutSolver(compAjout);
        SacADos sac = new SacADos(3, budgets, objets);
        
        SacADos solAjout = ajoutSolver.solve(sac);
               
        System.out.println("\n\n*** SOLUTION GLOUTONNE PAR AJOUT ***");
        int utilTotAjout = 0;
        int[] coutsTotAjout = {0, 0, 0};
        for (Objet o : solAjout.getObjets()) {
            o.afficherObjet();
            utilTotAjout += o.getUtilite();
            int[] c = o.getCouts();
            coutsTotAjout[0] += c[0];
            coutsTotAjout[1] += c[1];
            coutsTotAjout[2] += c[2];
        }
        System.out.println("Utilité totale = " + utilTotAjout);
        System.out.println("Coûts totaux [eco, env, soc] = ["
                + coutsTotAjout[0] + ", "
                + coutsTotAjout[1] + ", "
                + coutsTotAjout[2] + "]");

        
    // 6) Glouton par RETRAIT
        GloutonRetraitSolver retraitSolver = new GloutonRetraitSolver(ajoutSolver);
        SacADos solRetrait = retraitSolver.solve(sac);

        System.out.println("\n\n*** SOLUTION GLOUTONNE PAR RETRAIT ***");
        int utilTotRetrait = 0;
        int[] coutsTotRetrait = {0, 0, 0};
        for (Objet o : solRetrait.getObjets()) {
            o.afficherObjet();
            utilTotRetrait += o.getUtilite();
            int[] c = o.getCouts();
            coutsTotRetrait[0] += c[0];
            coutsTotRetrait[1] += c[1];
            coutsTotRetrait[2] += c[2];
        }
        System.out.println("Utilité totale = " + utilTotRetrait);
        System.out.println("Coûts totaux [eco, env, soc] = ["
                + coutsTotRetrait[0] + ", "
                + coutsTotRetrait[1] + ", "
                + coutsTotRetrait[2] + "]");

    }
}

