package solveur.glouton;

import java.util.*;
import sacADos.Objet;

/**
 * Interface commune pour les solveurs gloutons.
 */
public interface Solver {
  /**
   * Résout l'instance et renvoie la liste d'objets sélectionnés.
   *
   * @return la solution sous forme de liste d'objets
   */
  List<Objet> resoudre();
}
