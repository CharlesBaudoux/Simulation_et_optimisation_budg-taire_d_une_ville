package solveur.glouton;

import java.util.*;
import sacADos.Objet;
import sacADos.Sac;

/**
 * Solveur glouton qui construit une solution par ajout d'objets selon
 * un comparateur heuristique (p.ex. true value, Fmax, ...).
 */
public class GloutonAjouterSolveur implements Solver {

  private Comparator<Objet> comparateur;
  private Sac sac;

  /**
   * Construit un solveur glouton par ajout.
   *
   * @param comparateur comparateur utilisé pour trier les objets
   * @param sac         instance du problème contenant budgets et objets
   */
  public GloutonAjouterSolveur(Comparator<Objet> comparateur, Sac sac) {
    this.comparateur = comparateur;
    this.sac = sac;
  }

  /**
   * {@inheritDoc}
   * <p>Construit la solution en ajoutant les objets triés et en annulant
   * l'ajout lorsque la contrainte devient insatisfaite.</p>
   */
  @Override
  public List<Objet> resoudre() {

    // 1) Liste triée selon l'heuristique (true value, Fmax, etc.)
    List<Objet> objetsTries = new ArrayList<>(sac.getObjets());
    objetsTries.sort(comparateur);

    // 2) Solution construite progressivement
    List<Objet> solution = new ArrayList<>();

    // 3) Ajout glouton
    for (Objet o : objetsTries) {
      solution.add(o);

      // Si on dépasse un budget → on annule l'ajout
      if (!sac.estAdmissible(solution)) {
        solution.remove(o);
      }
    }

    return solution;
  }

  /**
   * Retourne la liste des objets triés selon le comparateur (utile pour affichage).
   *
   * @return liste d'objets triés
   */
  public List<Objet> getObjetTrié() {
    List<Objet> tri = new ArrayList<>(sac.getObjets());
    tri.sort(comparateur);
    return tri;
  }
}
