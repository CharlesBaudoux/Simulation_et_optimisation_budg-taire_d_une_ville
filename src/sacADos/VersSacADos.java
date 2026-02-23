package sacADos;
import java.io.*;  
import java.util.*;
import Equipe_Municipale.projet;
import Equipe_Municipale.Sector;

/**
 * Fournit des utilitaires pour convertir des {@link Equipe_Municipale.projet}
 * en instances de {@link Sac} adaptées aux différents cas d'utilisation.
 */
public class VersSacADos {

    // ============================================================
    //      OPTION A : 3 budgets (économique, social, environnement)
    // ============================================================
    /**
     * Construit un {@link Sac} en utilisant trois budgets (économique, social,
     * environnemental). Chaque projet est transformé en {@link Objet} dont
     * les coûts correspondent aux trois composantes.
     *
     * @param projets     liste des projets à convertir
     * @param budgetEco   budget disponible pour la dimension économique
     * @param budgetSocial budget disponible pour la dimension sociale
     * @param budgetEnv   budget disponible pour la dimension environnementale
     * @return une instance de {@link Sac} construite à partir des projets
     */
    public static Sac fromProjetsTypeImpact(List<projet> projets,int budgetEco,int budgetSocial,int budgetEnv) {

        List<Objet> objets = new ArrayList<>();

        for (projet p : projets) {
            List<Integer> couts = Arrays.asList(
                    p.getCoutEconomique(),
                    p.getCoutSocial(),
                    p.getCoutEnvironnemental()
            );

            Objet o = new Objet(
                    p.getTitre(),
                    p.getBenefice(),
                    couts
            );

            objets.add(o);
        }

        List<Integer> budgets = Arrays.asList(budgetEco, budgetSocial, budgetEnv);
        return new Sac(budgets, objets);
    }

    // ============================================================
    //     OPTION B : 5 budgets (un par secteur, coût = économie)
    // ============================================================
    /**
     * Construit un {@link Sac} en utilisant un budget par secteur. Le coût
     * retenu pour chaque projet correspond au coût économique et les budgets
     * sont ordonnés selon l'énumération {@link Sector}.
     *
     * @param projets         liste des projets à convertir
     * @param budgetsSecteurs map secteur→budget
     * @return une instance de {@link Sac} construite à partir des projets
     */
    public static Sac fromProjetsParSecteur(List<projet> projets,
            Map<Sector, Integer> budgetsSecteurs) {

		List<Objet> objets = new ArrayList<>();
		
		// On définit l'ordre précis des dimensions (identique à celui des budgets plus bas)
		List<Sector> ordreSecteurs = Arrays.asList(
		Sector.SPORT, 
		Sector.SANTE, 
		Sector.EDUCATION, 
		Sector.CULTURE, 
		Sector.ATT_ECONOMIE
		);
		
		for (projet p : projets) {
		// On prépare une liste de 5 coûts initialisés à 0
		List<Integer> couts = new ArrayList<>(Collections.nCopies(5, 0));
		
		// On trouve l'indice correspondant au secteur du projet
		int indexSecteur = ordreSecteurs.indexOf(p.getSecteur());
		
		if (indexSecteur != -1) {
		// On place le coût économique UNIQUEMENT dans la dimension correspondante
		couts.set(indexSecteur, p.getCoutEconomique());
		}
		
		// Création de l'objet avec le vecteur de coûts complet (ex: [0, 500, 0, 0, 0])
		Objet o = new Objet(p.getTitre(), p.getBenefice(), couts);
		objets.add(o);
		}
		
		// Budgets dans le même ordre que 'ordreSecteurs'
		List<Integer> budgets = new ArrayList<>();
		for (Sector s : ordreSecteurs) {
		budgets.add(budgetsSecteurs.get(s));
		}
		
		return new Sac(budgets, objets);
		}

    /**
     * Lit une instance de sac à dos depuis un fichier au format classique
     * (n, k, opt, utilités, matrice de coûts, budgets) et renvoie la
     * représentation {@link Sac} correspondante.
     *
     * @param path chemin du fichier à lire
     * @return l'instance de {@link Sac} créée, ou {@code null} en cas d'erreur
     */
    public static Sac fromFile(String path) {

        try (Scanner sc = new Scanner(new java.io.File(path))) {

            // 1) n = nb d'objets, k = nb de contraintes, opt ignoré
            int n = sc.nextInt(); // nombre d'objets
            int k = sc.nextInt(); // nombre de contraintes
            int opt = sc.nextInt(); // optimum (peut être ignoré)

            // 2) utilités
            int[] utilites = new int[n];
            for (int i = 0; i < n; i++) {
                utilites[i] = sc.nextInt();
            }

            // 3) matrice de coûts (k lignes, n colonnes)
            int[][] couts = new int[k][n];
            for (int l = 0; l < k; l++) {        // pour chaque contrainte
                for (int i = 0; i < n; i++) {    // pour chaque objet
                    couts[l][i] = sc.nextInt();
                }
            }

            // 4) budgets (k entiers)
            List<Integer> budgets = new ArrayList<>();
            for (int l = 0; l < k; l++) {
                budgets.add(sc.nextInt());
            }

            // 5) construction des objets
            List<Objet> objets = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                List<Integer> coutObj = new ArrayList<>();
                for (int l = 0; l < k; l++) {
                    coutObj.add(couts[l][i]);  // coût de l'objet i sur la contrainte l
                }
                Objet o = new Objet("Obj" + (i+1), utilites[i], coutObj);
                objets.add(o);
            }

            // 6) création du sac
            return new Sac(budgets, objets);

        } catch (Exception e) {
            System.err.println("Erreur lors de la lecture du fichier : " + e.getMessage());
            return null;
        }
    }

    

    
}
