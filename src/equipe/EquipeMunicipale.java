package equipe;
import java.util.ArrayList;

/**
* @author Lydia Chloe Zein
**/


/**
 * Classe représentant une équipe municipale composée :
 * - de trois évaluateurs (éco, social, environnemental),
 * - d'un élu,
 * - d'une liste d'experts.
 */
public class EquipeMunicipale {
    private Evaluateur evaluateur1;
    private Evaluateur evaluateur2;
    private Evaluateur evaluateur3;
    private Elu elu;
    private Expert listeExperts[]; 

    /**
     * Constructeur vide (utilisé pour créer une équipe non initialisée).
     */
    public EquipeMunicipale() {
    }

    /**
     * Constructeur complet permettant d'initialiser une équipe municipale.
     *
     * @param evaluateur1 évaluateur économique
     * @param evaluateur2 évaluateur social
     * @param evaluateur3 évaluateur environnemental
     * @param elu          élu responsable
     * @param listeExperts liste d'experts consultables
     */
    public EquipeMunicipale(Evaluateur evaluateur1, Evaluateur evaluateur2, Evaluateur evaluateur3, Elu elu, Expert listeExperts[]) {
        
    	if (evaluateur1 == null || evaluateur2 == null || evaluateur3 == null) {
            throw new IllegalArgumentException("Erreur : Les trois évaluateurs doivent être non null.");
        }

        if (elu == null) {
            throw new IllegalArgumentException("Erreur : L'élu doit être non null.");
        }

        if (listeExperts == null) {
            throw new IllegalArgumentException("Erreur : La liste d'experts ne doit pas être null.");
        }

        for (Expert e : listeExperts) {
            if (e == null) {
                throw new IllegalArgumentException("Erreur : La liste d'experts ne doit pas contenir null.");
            }
        }
    	
    	this.evaluateur1 = evaluateur1;
        this.evaluateur2 = evaluateur2;
        this.evaluateur3 = evaluateur3;
        this.elu = elu;
        this.listeExperts = listeExperts;
    }
    
    private ArrayList<Projet> projets = new ArrayList<>();
    
    /**
     * Permet de générer un projet
     */
    public void genererProjets() {
        projets.clear();
        
        if (listeExperts == null || listeExperts.length == 0 || elu == null || evaluateur1 == null || evaluateur2 == null || evaluateur3 == null) {
            initialiserParDefaut();
        }
        

        for (Expert e : listeExperts) {
            ArrayList<Projet> projetsExpert = e.proposerProjets();

            for (Projet p : projetsExpert) {
                evaluateur1.evaluerProjet(p);
                evaluateur2.evaluerProjet(p);
                evaluateur3.evaluerProjet(p);

                elu.attribuerBenefice(p);
                projets.add(p);
            }
        }

    }
    
    /**
     * Initialise une équipe avec des valeurs prises arbitrairement
     */
    private void initialiserParDefaut() {
    	evaluateur1 = new Evaluateur("Makhloufi", "Lydia", 35, Evaluateur.Specialisation.ECONOMIQUE);
        evaluateur2 = new Evaluateur("Miled", "Zinou", 36, Evaluateur.Specialisation.SOCIAL);
        evaluateur3 = new Evaluateur("Chavelas", "Chloé", 37, Evaluateur.Specialisation.ENVIRONNEMENTAL);

        elu = new Elu("Mlika", "Yasmine", 45);


        listeExperts = new Expert[] {
        	new Expert("Pinabel", "Tom", 40, new Secteur[] { Secteur.Sport, Secteur.Sante }),
            new Expert("Hallioua", "Tana", 42, new Secteur[] { Secteur.Education, Secteur.Culture }),
            new Expert("Sellam", "Hanna", 50, new Secteur[] { Secteur.AttractiviteEco, Secteur.Sante }),
            new Expert("Levy", "Gabriel", 57, new Secteur[] { Secteur.Sport, Secteur.Education }),
            new Expert("Andreopoulou", "Zoï", 49, new Secteur[] { Secteur.Culture, Secteur.AttractiviteEco })
            };
    }
    
    /**
     * Génère des projets par secteurs
     */
    public void genererProjetsparSecteurs() {
        projets.clear();
        
        if (listeExperts == null || listeExperts.length == 0 || elu == null || evaluateur1 == null ) {
            initialiserParDefautSecteurs();
        }
        

        for (Expert e : listeExperts) {
            ArrayList<Projet> projetsExpert = e.proposerProjets();

            for (Projet p : projetsExpert) {
                evaluateur1.evaluerProjet(p);
                elu.attribuerBenefice(p);
                projets.add(p);
            }
        }
    }
    
    /**
     * Permet d'initialiser de l'équipe municipale lorsque le budget ne prend en compte que le coût économique (1 budget par secteur)
     */
    private void initialiserParDefautSecteurs() {
    	evaluateur1 = new Evaluateur("Makhloufi", "Lydia", 35, Evaluateur.Specialisation.ECONOMIQUE);
     

        elu = new Elu("Mlika", "Yasmine", 45);

        listeExperts = new Expert[] {
        	new Expert("Pinabel", "Tom", 40, new Secteur[] { Secteur.Sport, Secteur.Sante, Secteur.Education }),
            new Expert("Hallioua", "Tana", 42, new Secteur[] { Secteur.Education, Secteur.Culture }),
            new Expert("Sellam", "Hanna", 50, new Secteur[] { Secteur.AttractiviteEco, Secteur.Sante }),
            new Expert("Levy", "Gabriel", 57, new Secteur[] { Secteur.Sport}),
            new Expert("Andreopoulou", "Zoï", 49, new Secteur[] { Secteur.Culture, Secteur.AttractiviteEco })
            };
    }
    
    /**
     * Permet au Main de récupérer les projets générés
     */
    public ArrayList<Projet> getProjets() {
        return projets;
    }
    
    /** getter pour l'attribut Elu
	 * @return Elu
	 * */
    public Elu getElu() {
        return elu;
    }
    
    /** getter pour l'attribut evaluateur1
   	 * @return evaluateur1
   	 * */
    public Evaluateur getEvaluateur1() {
        return evaluateur1;
    }

    /** getter pour l'attribut evaluateur2
   	 * @return evaluateur2
   	 * */
    public Evaluateur getEvaluateur2() {
        return evaluateur2;
    }

    /** getter pour l'attribut evaluateur3
   	 * @return evaluateur3
   	 * */
    public Evaluateur getEvaluateur3() {
        return evaluateur3;
    }

    /** getter pour l'attribut listeExperts
   	 * @return listeExperts
   	 * */
    public Expert[] getListeExperts() {
        return listeExperts;
    }


   
}
