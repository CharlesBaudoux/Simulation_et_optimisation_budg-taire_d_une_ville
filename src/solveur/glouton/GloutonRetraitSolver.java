package solveur.glouton;

import java.util.*;
import sacADos.Objet;
import sacADos.Sac;

/**
 * Solveur glouton basé sur une phase de retrait puis une phase de réajout.
 */
public class GloutonRetraitSolver implements Solver {

  private Comparator<Objet> comparateurRetrait;
  private Comparator<Objet> comparateurAjout;
  private Sac sac;

  /**
   * Construit un solveur retrait+ajout.
   *
   * @param comparateurRetrait comparateur utilisé pour ordonner les objets à retirer
   * @param comparateurAjout   comparateur utilisé pour la phase de réajout
   * @param sac                instance du problème
   */
  public GloutonRetraitSolver(Comparator<Objet> comparateurRetrait,
      Comparator<Objet> comparateurAjout,
      Sac sac) {
    this.comparateurRetrait = comparateurRetrait;
    this.comparateurAjout = comparateurAjout;
    this.sac = sac;
  }

  /**
   * {@inheritDoc}
   * <p>Part d'une solution contenant tous les objets, retire des éléments
   * jusqu'à respecter les budgets, puis tente des réajouts gloutons.</p>
   */
  @Override
  public List<Objet> resoudre() {

    // 1) On part de tous les objets
    List<Objet> solution = new ArrayList<>(sac.getObjets());

    // 2) Tri selon comparateur retrait (moins intéressant -> + intéressant)
    solution.sort(comparateurRetrait);

    Iterator<Objet> it = solution.iterator();

    while (!sac.estAdmissible(solution) && it.hasNext()) {
      it.next();
      it.remove();
    }

    // 4) Phase de réajout (glouton ajouter)
    GloutonAjouterSolveur solveurAjout = new GloutonAjouterSolveur(comparateurAjout, sac);

    List<Objet> objetsTriés = solveurAjout.getObjetTrié();

    for (Objet o : objetsTriés) {

      if (!solution.contains(o)) {
        solution.add(o);
        if (!sac.estAdmissible(solution)) {
          solution.remove(o); // rollback
        }
      }
    }

    return solution;
  }
}
