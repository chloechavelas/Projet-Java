package equipe;

import java.util.Random;

/**
 * Classe représentant un élu.
 * L'élu attribue un bénéfice global aux projets.
 */
public class Elu extends Personne {

    private Random rand = new Random();

    /**
     * Constructeur d'un élu.
     *
     * @param nom nom de l'élu
     * @param prenom prénom de l'élu
     * @param age âge de l'élu
     */
    public Elu(String nom, String prenom, int age) {
        super(nom, prenom, age);
    }

    /**
     * Attribue un bénéfice à un projet.
     *
     * @param p projet auquel on attribue un bénéfice
     */
    public void attribuerBenefice(Projet p) {
        // Bénéfice simple et réaliste
        int benefice = 10 + rand.nextInt(91); // entre 10 et 100
        p.setBenefice(benefice);
    }

    @Override
    public String toString() {
        return "Élu : " + super.toString();
    }
}
