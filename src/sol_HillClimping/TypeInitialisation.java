package sol_HillClimping;

/**
 * Types d'initialisation possibles pour l'heuristique de hill-climbing :
 * - {@code AJOUT} : solution initiale obtenue par un glouton d'ajout.
 * - {@code RETRAIT} : solution initiale obtenue par un glouton de retrait.
 */
public enum TypeInitialisation {
    AJOUT,
    RETRAIT
}
