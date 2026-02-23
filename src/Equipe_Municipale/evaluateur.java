package Equipe_Municipale;

import java.util.Random;

/**
 * Represente un evaluateur au sein de l'equipe municipale.
 * <p>
 * Chaque évaluateur possède une spécialisation unique parmi :
 * <ul>
 * <li>ECONOMIQUE</li>
 * <li>SOCIAL</li>
 * <li>ENVIRONNEMENTAL</li>
 * </ul>
 * Conformément au cahier des charges du projet, les évaluateurs sont
 * responsables d'attribuer les differents couts d'un projet en fonction
 * de leur specialisation. Ces valeurs sont ensuite utilisees dans la
 * modélisation du problème du sac à dos.
 * </p>
 *
 * <p>
 * Cette classe hérite de {@link Travailleur}, ce qui lui fournit les
 * informations personnelles nécessaires à l’identification du membre.
 * </p>
 *
 * <p>
 * Cette classe est {@code final} car son comportement est fixé par le sujet
 * et n’a pas vocation à être étendu.
 * </p>
 */
public final class evaluateur extends Travailleur {

  /** Specialisation de l'evaluateur (economique, social ou environnemental). */
  private Specialisation spe;

  /**
   * Construit un evaluateur a partir de son identite et de sa specialisation.
   *
   * @param nom    nom de l'evaluateur
   * @param prenom prenom de l'evaluateur
   * @param age    age de l'evaluateur
   * @param spe    specialisation associee a cet evaluateur
   */
  public evaluateur(String nom, String prenom, int age, Specialisation spe) {
    super(nom, prenom, age);
    this.spe = spe;
  }

  /**
   * Retourne la specialisation de l'evaluateur.
   *
   * @return la spécialisation parmi {@link Specialisation}
   */
  public Specialisation getSpecialisation() {
    return spe;
  }

  /**
   * Simule le travail de l'évaluateur dans la chaîne d'évaluation des projets.
   * <p>
   * Cette methode affiche une phrase indiquant que l'evaluateur traite le cout
   * relatif a sa specialisation.
   * </p>
   */
  @Override
  public void travailler() {
    System.out.println(prenom + " evalue le cout " + spe.toString().toLowerCase());
  }

  /**
   * Attribue un cout aleatoire compris entre 0 et 1000 au projet donne,
   * selon la specialisation de l'evaluateur.
   * <p>
   * Les coûts définis sont :
   * <ul>
   * <li><strong>Economique</strong> → {@link projet#setEconomique(int)}</li>
   * <li><strong>Social</strong> → {@link projet#setSocial(int)}</li>
   * <li><strong>Environnemental</strong> →
   * {@link projet#setEnvironnemental(int)}</li>
   * </ul>
   * </p>
   *
   * @param projets le projet dont il faut fixer le coût lié à la spécialisation
   *
   * @throws IllegalArgumentException si {@code projets} est {@code null}
   */
  public void coutProjet(projet projets) {

    if (projets == null) {
      throw new IllegalArgumentException("Le projet ne peut pas être null.");
    }

    Random rand = new Random();
    int valeur = rand.nextInt(1001);

    switch (spe) {
      case ECONOMIQUE:
        projets.setEconomique(valeur);
        break;

      case ENVIRONNEMENTAL:
        projets.setEnvironnemental(valeur);
        break;

      case SOCIAL:
        projets.setSocial(valeur);
        break;
    }
  }
}
