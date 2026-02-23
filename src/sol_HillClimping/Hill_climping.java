package sol_HillClimping;

import java.util.*;
import sacADos.*;
import sacADos.Objet;
import solveur.glouton.*;

/**
 * Implémente une heuristique de hill-climbing pour le sac à dos multidimensionnel.
 * <p>
 * L'algorithme démarre d'une solution initiale (glouton par ajout ou retrait)
 * puis explore des voisins aléatoires pour tenter d'améliorer la solution
 * selon l'utilité totale.
 * </p>
 */
public class Hill_climping {

    private Sac sac;
    private int t;               // nombre max d’objets retirés / ajoutés
    private int kVoisins;        // nombre de voisins aléatoires testés
    private Comparator<Objet> comparateur;

    private List<Objet> solutionCourante;
    private Random random = new Random();

    // ===============================================================
    //                          CONSTRUCTEUR
    // ===============================================================
    /**
     * Construit l'instance de hill-climbing avec les paramètres fournis
     * et initialise la solution de départ selon {@code typeInit}.
     *
     * @param comparateur        comparateur utilisé pour trier/évaluer les objets
     * @param sac                instance du problème (budgets et objets)
     * @param t                  nombre maximal d'objets à retirer/ajouter pour générer un voisin
     * @param kVoisins           nombre de voisins aléatoires testés à chaque itération
     * @param typeInit           type d'initialisation (AJOUT ou RETRAIT)
     * @param comparateurRetrait comparateur utilisé pour l'initialisation par retrait (peut être null si non utilisé)
     */
    public Hill_climping(
            Comparator<Objet> comparateur,
            Sac sac,
            int t,
            int kVoisins,
            TypeInitialisation typeInit,
            Comparator<Objet> comparateurRetrait // utile si RETRAIT est choisi
    ) {
        this.sac = sac;
        this.t = t;
        this.kVoisins = kVoisins;
        this.comparateur = comparateur;

        // -------- SOLUTION INITIALE SELON LE CHOIX --------
        switch (typeInit) {

            case AJOUT:
                GloutonAjouterSolveur solveurAjout = new GloutonAjouterSolveur(comparateur, sac);
                this.solutionCourante = solveurAjout.resoudre();  // ✅ Utilisation correcte
                break;

            case RETRAIT:
                if (comparateurRetrait == null) {
                    throw new IllegalArgumentException("Comparateur pour Retrait requis !");
                }
                GloutonRetraitSolver solveurRetrait =
                        new GloutonRetraitSolver(comparateurRetrait, comparateur, sac);
                this.solutionCourante = new ArrayList<>(solveurRetrait.resoudre());
                break;

            default:
                throw new IllegalArgumentException("Type d'initialisation inconnu.");
        }
    }

    // ===============================================================
    //                          RESOUDRE
    // ===============================================================
    /**
     * Exécute l'algorithme de hill-climbing jusqu'à stabilisation
     * et renvoie la solution trouvée.
     *
     * @return la liste d'objets correspondant à la solution finale
     */
    public List<Objet> resoudre() {

        boolean improvement = true;

        while (improvement) {

            List<Objet> voisin = meilleurVoisinAleatoire(solutionCourante);

            if (voisin != null && utilite(voisin) > utilite(solutionCourante)) {
                solutionCourante = voisin;
            } else {
                improvement = false; // optimum local atteint
            }
        }

        return solutionCourante;
    }

    // ===============================================================
    //             GENERATION DE K VOISINS ALEATOIRES
    // ===============================================================
    private List<Objet> meilleurVoisinAleatoire(List<Objet> solution) {

        List<Objet> best = new ArrayList<>(solution);

        for (int i = 0; i < kVoisins; i++) {

            List<Objet> candidate = genererVoisinAleatoire(solution);

            if (candidate != null &&
                sac.estAdmissible(candidate) &&
                utilite(candidate) > utilite(best)) {

                best = candidate;
            }
        }

        return best;
    }

    // ===============================================================
    //         GENERATION D’UN VOISIN ALEATOIRE SELON t
    // ===============================================================
    private List<Objet> genererVoisinAleatoire(List<Objet> solution) {

        List<Objet> neighbor = new ArrayList<>(solution);

        int nbRetrait = random.nextInt(t + 1);
        int nbAjout   = random.nextInt(t + 1);

        // -------- RETRAITS --------
        List<Objet> solCopy = new ArrayList<>(solution);
        for (int i = 0; i < nbRetrait && !solCopy.isEmpty(); i++) {
            Objet o = solCopy.remove(random.nextInt(solCopy.size()));
            neighbor.remove(o);
        }

        // -------- AJOUTS --------
        List<Objet> horsSolution = new ArrayList<>();
        for (Objet o : sac.getObjets()) {
            if (!neighbor.contains(o)) {
                horsSolution.add(o);
            }
        }

        for (int i = 0; i < nbAjout && !horsSolution.isEmpty(); i++) {
            Objet o = horsSolution.remove(random.nextInt(horsSolution.size()));
            neighbor.add(o);
        }

        return sac.estAdmissible(neighbor) ? neighbor : null;
    }

    // ===============================================================
    //                   CALCUL UTILITE TOTALE
    // ===============================================================
    private int utilite(List<Objet> solution) {
        return solution.stream().mapToInt(Objet::getUtilite).sum();
    }
}
