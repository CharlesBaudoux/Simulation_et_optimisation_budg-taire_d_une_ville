package solveur.glouton;

import java.util.*;
import sacADos.Objet;
import sacADos.Sac;

/**
 * Solveur glouton par retrait utilisant l'heuristique dynamique F_nv.
 * <p>
 * Stratégie :
 * 1. Part de tous les objets.
 * 2. Tant que le sac n'est pas admissible :
 * - Identifie les dimensions L où le dépassement de budget est maximal.
 * - Calcule f_nv = utilité / max(coût sur L) pour chaque objet.
 * - Retire l'objet ayant le plus petit score f_nv.
 * 3. Tente de rajouter des objets (phase d'ajout standard).
 * </p>
 */
public class GloutonRetraitNvSolver implements Solver {

    private Sac sac;
    private Comparator<Objet> comparateurAjout;

    /**
     * Constructeur.
     *
     * @param sac              Instance du problème
     * @param comparateurAjout Comparateur pour la phase de ré-ajout (ex: TrueValue ou FMax)
     */
    public GloutonRetraitNvSolver(Sac sac, Comparator<Objet> comparateurAjout) {
        this.sac = sac;
        this.comparateurAjout = comparateurAjout;
    }

    @Override
    public List<Objet> resoudre() {
        // 1. On part de la solution complète
        List<Objet> solution = new ArrayList<>(sac.getObjets());

        // 2. Phase de RETRAIT DYNAMIQUE
        while (!sac.estAdmissible(solution) && !solution.isEmpty()) {
            
            // A. Identifier L (les dimensions avec le pire dépassement)
            List<Integer> L = identifierDimensionsCritiques(solution);

            // B. Trouver l'objet le "moins intéressant" selon F_nv
            // Critère : On retire celui qui a le plus petit (Utilité / Coût_Max_sur_L)
            Objet aRetirer = null;
            double minScore = Double.MAX_VALUE;

            for (Objet o : solution) {
                double score = calculerFnv(o, L);
                
                if (score < minScore) {
                    minScore = score;
                    aRetirer = o;
                }
            }

            // C. Retrait de l'objet
            if (aRetirer != null) {
                solution.remove(aRetirer);
            } else {
                // Sécurité : si on ne trouve rien à retirer (cas improbable), on arrête
                break;
            }
        }

        // 3. Phase de RÉ-AJOUT (Utilise votre classe existante)
        GloutonAjouterSolveur solveurAjout = new GloutonAjouterSolveur(comparateurAjout, sac);
        List<Objet> objetsTries = solveurAjout.getObjetTrié();

        for (Objet o : objetsTries) {
            if (!solution.contains(o)) {
                solution.add(o);
                if (!sac.estAdmissible(solution)) {
                    solution.remove(o); // Annuler si ça dépasse
                }
            }
        }

        return solution;
    }

    /**
     * Identifie les indices des budgets qui souffrent du plus gros dépassement.
     */
    private List<Integer> identifierDimensionsCritiques(List<Objet> solution) {
        List<Integer> conso = sac.sommeCouts(solution);
        List<Integer> budgets = sac.getBudget();
        
        long maxDepassement = Long.MIN_VALUE;

        // Étape 1 : Trouver la valeur du pire dépassement
        for (int i = 0; i < sac.getDimension(); i++) {
            long depassement = (long) conso.get(i) - budgets.get(i);
            if (depassement > maxDepassement) {
                maxDepassement = depassement;
            }
        }

        // Étape 2 : Collecter les indices correspondant à ce pire dépassement
        List<Integer> L = new ArrayList<>();
        for (int i = 0; i < sac.getDimension(); i++) {
            long depassement = (long) conso.get(i) - budgets.get(i);
            if (depassement == maxDepassement) {
                L.add(i);
            }
        }
        return L;
    }

    /**
     * Calcule le score F_nv pour un objet donné.
     * f_nv = u_i / max({c_i^l pour l dans L})
     */
    private double calculerFnv(Objet o, List<Integer> L) {
        int maxCoutSurL = 0;

        // Trouver le coût max de l'objet uniquement sur les dimensions critiques
        for (int indexDim : L) {
            int cout = o.getCouts().get(indexDim);
            if (cout > maxCoutSurL) {
                maxCoutSurL = cout;
            }
        }

        // Gestion de la division par zéro (objet gratuit sur les dimensions critiques)
        // Un objet qui ne coûte rien sur les problèmes actuels est "infiniment intéressant" à garder.
        if (maxCoutSurL == 0) {
            return Double.MAX_VALUE;
        }

        return (double) o.getUtilite() / maxCoutSurL;
    }
}