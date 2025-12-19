package equipe;
import java.util.ArrayList;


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
    private Expert listeExperts[]; // voir si faire une ArrayList à la place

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
    
    public void genererProjets() {
        projets.clear();
        
        if (listeExperts == null || listeExperts.length == 0
                || elu == null || evaluateur1 == null || evaluateur2 == null || evaluateur3 == null) {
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
        
    private void initialiserParDefaut() {
    	evaluateur1 = new Evaluateur("EvalEco", "A", 35, Evaluateur.Specialisation.ECONOMIQUE);
        evaluateur2 = new Evaluateur("EvalSoc", "B", 36, Evaluateur.Specialisation.SOCIAL);
        evaluateur3 = new Evaluateur("EvalEnv", "C", 37, Evaluateur.Specialisation.ENVIRONNEMENTAL);

        elu = new Elu("Elu", "D", 45);

        listeExperts = new Expert[] {
        new Expert("Expert1", "E", 40, new Secteur[] { Secteur.Sport, Secteur.Sante }),
        new Expert("Expert2", "F", 42, new Secteur[] { Secteur.Education, Secteur.Culture }),
        new Expert("Expert3", "G", 50, new Secteur[] { Secteur.AttractiviteEco })
        };
    }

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
    
    private void initialiserParDefautSecteurs() {
    	evaluateur1 = new Evaluateur("EvalEco", "A", 35, Evaluateur.Specialisation.ECONOMIQUE);
     

        elu = new Elu("Elu", "D", 45);

        listeExperts = new Expert[] {
        new Expert("Expert1", "E", 40, new Secteur[] { Secteur.Sport, Secteur.Sante }),
        new Expert("Expert2", "F", 42, new Secteur[] { Secteur.Education, Secteur.Culture }),
        new Expert("Expert3", "G", 50, new Secteur[] { Secteur.AttractiviteEco })
        };
    }
    
    /**
     * Permet au Main de récupérer les projets générés.
     */
    public ArrayList<Projet> getProjets() {
        return projets;
    }

   
}
