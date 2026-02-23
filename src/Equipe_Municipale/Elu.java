package Equipe_Municipale;

import java.util.Random;

/**
 * Represente l'elu de la municipalite dans l'equipe de travail.
 * <p>
 * Dans le cadre du projet decrit dans le sujet, l'elu est le membre charge
 * d'evaluer le <strong>benefice potentiel</strong> d'un projet. Contrairement
 * aux evaluateurs,
 * qui evaluent les couts selon leur specialisation, l'elu attribue une
 * estimation
 * du gain attendu pour la collectivité. Cette valeur intervient ensuite dans
 * l'integration du projet dans le probleme du sac a dos multidimensionnel.
 * </p>
 *
 * <p>
 * Cette classe hérite de {@link Travailleur}, et conserve donc les informations
 * personnelles necessaires a l'identification du membre de l'equipe municipale.
 * </p>
 *
 * <p>
 * Cette classe est {@code final} car le rôle de l’élu est strictement
 * défini par le sujet et n’a pas vocation à être étendu.
 * </p>
 */
public final class Elu extends Travailleur {

  /**
   * Construit un nouvel elu a partir de son nom, prenom et age.
   *
   * @param nom    nom de l'elu
   * @param prenom prenom de l'elu
   * @param age    age de l'elu
   */
  public Elu(String nom, String prenom, int age) {
    super(nom, prenom, age);
  }

  /**
   * Simule l'activite principale de l'elu dans la chaine d'evaluation :
   * l'estimation du benefice d'un projet.
   * <p>
   * Cette méthode n’a pas d’impact direct sur les données ; elle sert
   * essentiellement d’affichage dans le déroulement textuel de la simulation.
   * </p>
   */
  @Override
  public void travailler() {
    System.out.println("evalue le benefice du projet");
  }

  /**
   * Attribue un bénéfice estimé à un projet.
   * <p>
   * Dans le projet fourni par le sujet, l'élu affecte un bénéfice aléatoire
   * compris entre 0 et 1000 au projet. Cette estimation est utilisée comme
   * <strong>utilité</strong> lors de la transformation du projet en
   * {@link sacADos.Objet}
   * dans la construction du sac à dos multidimensionnel.
   * </p>
   *
   * @param projets le projet à modifier
   *
   * @throws IllegalArgumentException si {@code projets} vaut {@code null}
   */
  public void benefProjet(projet projets) {
    if (projets == null) {
      throw new IllegalArgumentException("Le projet ne peut pas être null.");
    }

    Random rand = new Random();
    int valeur = rand.nextInt(1001); // valeur entre 0 et 1000
    projets.setBenefice(valeur);
  }
}
