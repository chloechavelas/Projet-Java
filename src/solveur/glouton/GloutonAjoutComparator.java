package solveur.glouton;

import sacADos.Objet; 

import java.util.Comparator;
import java.util.Random;
/**
* Comparator utilisé pour la méthode gloutonne par ajout.
* Il compare deux objets en calculant une fonction d’intérêt
* (utilité / somme des coûts) afin de déterminer lequel est
* prioritaire. En cas d’égalité, on départage d’abord sur le
* coût environnemental, puis sur le coût social, et enfin au
* hasard si tout est identique ou que l'attribut de coût n'est pas de taille 3.
*/
/**
* @author Zein 
* @version 1
*
**/


public class GloutonAjoutComparator implements  Comparator<Objet> {
	 private Random random = new Random();
	 private final int k;
	 
	 public GloutonAjoutComparator(int k) {
		 if (k <= 0) {
	            throw new IllegalArgumentException("La dimension k doit être strictement positive.");
	        }
		 this.k = k;
	 }
	 
	 /** Calcule l'"intérêt" de l'objet en suivant la règle suivante : f(o1) = utilite(o1)/(cout0(o1) + ... + cout2(oc.length))
	  * @param o objet dont on souhaite calculer l'"intérêt"
	  * @return intérêt de l'objet o selon formule ci-dessus
	  * */

	 private double interet(Objet o){
		 if (o == null) {
	            throw new IllegalArgumentException("Objet null dans le comparator.");
	        }

		 int[] c = o.getCouts();
		 
		 if (c == null) {
	            throw new IllegalArgumentException("Tableau de coûts null pour l'objet " + o.getId());
	        }

	        if (c.length != k) {
	            throw new IllegalArgumentException("Dimension des coûts incompatible avec k pour l'objet " + o.getId());
	        }
	        
		 int somme=0;
		 for(int i=0; i<c.length; i++) {	 
			 somme += c[i];
		 }
		 if (somme == 0) {
			 System.out.println("ERREUR : somme des coûts = 0 pour l'objet " + o.getId() +". On ne peut pas diviser par 0");
			 return (double) o.getUtilite()/0.1;
	      }
		 return (double) o.getUtilite() / somme;
	 }
	 
	 /** Compare deux objets o1 et o2 en suivant la règle suivante : o1 est plus intéressant que o2 si interet(o1) > interet(o2)
	  * @param o1 premier objet que l'on souhaite comparer
	  * @param o2 deuxième objet que l'on souhaite comparer
	  * @return -1 si l'objet 1 est considéré comme plus intéressant que l'objet 2 et 1 sinon
	  **/ 
	 @Override
	 public int compare(Objet o1, Objet o2) {
		 if (o1 == null || o2 == null) {
	            throw new IllegalArgumentException("Comparaison avec un objet null.");
	      }
		 double f1 = interet(o1);
	     double f2 = interet(o2);
	     
	     if (f1 > f2) return -1; 
	     if (f1 < f2) return 1; 
	     
	     if (k==3) {// Si la dimension du budget est de 3
	    	 int env1 = o1.getCouts()[1];// On considere que le coût environnemental est le deuxième de la liste des couts
	    	 int env2 = o2.getCouts()[1];
	    	 if (env1 < env2) return -1; 
	    	 if (env1 > env2) return 1;
	    	 
	    	 int soc1 = o1.getCouts()[2];// On considere que le coût social est le troisième de la liste couts associé à l'objet
	    	 int soc2 = o2.getCouts()[2];
	    	 if (soc1 < soc2) return -1;
	    	 if (soc1 > soc2) return 1;
	    }
	       return random.nextBoolean() ? -1 : 1;
	 }

}
