package equipe;

import java.util.Random;

/**
* @author Lydia Chloe Zein
**/

/**
 * Classe représentant un évaluateur.
 * Chaque évaluateur est spécialisé dans un type de coût
 * (économique, social ou environnemental).
 */
public class Evaluateur extends Personne {

    // Type de spécialisation de l'évaluateur
    public enum Specialisation {
        ECONOMIQUE,
        SOCIAL,
        ENVIRONNEMENTAL
    }

    private Specialisation specialisation;
    private Random rand = new Random();

    /**
     * Constructeur d'un évaluateur.
     *
     * @param nom nom de l'évaluateur
     * @param prenom prénom de l'évaluateur
     * @param age âge de l'évaluateur
     * @param specialisation spécialisation de l'évaluateur
     */
    public Evaluateur(String nom, String prenom, int age, Specialisation specialisation) {
        super(nom, prenom, age);
        this.specialisation = specialisation;
    }

    /**
     * Évalue un projet en attribuant un coût selon la spécialisation.
     * @param p projet à évaluer
     */
    public void evaluerProjet(Projet p) {
        int cout = 1 + rand.nextInt(50);

        switch (specialisation) {
            case ECONOMIQUE:
                p.setCoutEco(cout);
                break;
            case SOCIAL:
                p.setCoutSocial(cout);
                break;
            case ENVIRONNEMENTAL:
                p.setCoutEnvironnement(cout);
                break;
        }
    }

    @Override
    public String toString() {
        return "Evaluateur (" + specialisation + ") : " + super.toString();
    }
}
