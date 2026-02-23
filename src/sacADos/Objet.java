package sacADos;

import java.util.*;

/**
 * Représente un objet candidat pour le sac à dos multidimensionnel.
 */
public class Objet {

  private int utilite;
  private List<Integer> cout;
  private String nom;

  /**
   * Construit un objet avec un nom, une utilité et une liste de coûts par dimension.
   *
   * @param nom     nom affichable de l'objet
   * @param utilite utilité (valeur) associée à l'objet
   * @param cout    liste des coûts par dimension
   */
  public Objet(String nom, int utilite, List<Integer> cout) {
    this.nom = nom;
    this.utilite = utilite;
    this.cout = cout;
  }

  public int getUtilite() {
    return utilite;
  }

  public List<Integer> getCouts() {
    return cout;
  }

  public String getNom() {
    return nom;
  }

}
