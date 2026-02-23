package Equipe_Municipale;

import java.util.*;

/**
 * Represente un expert de l'equipe municipale, charge de generer la partie
 * descriptive des projets.
 * <p>
 * Contrairement aux evaluateurs et a l'elu, l'expert n'intervient pas dans
 * l'evaluation des benefices ou des couts. Son role, tel que defini dans le
 * sujet du projet, consiste à :
 * <ul>
 * <li>attribuer un <strong>titre</strong> cohérent à un projet,</li>
 * <li>fournir une <strong>description</strong> correspondante,</li>
 * <li>associer le projet à un <strong>secteur</strong> parmi ceux dont il est
 * spécialiste.</li>
 * </ul>
 * 
 * Chaque expert possède une liste de secteurs dans lesquels il est compétent.
 * Il ne peut attribuer un projet que si celui-ci appartient à l’un de ses
 * domaines de specialite.
 * </p>
 *
 * <p>
 * Cette classe est {@code final} car son comportement est fixé par le sujet
 * et n’a pas vocation à être étendu.
 * </p>
 */
public final class expert extends Travailleur {

  /** Liste des secteurs de specialisation de l'expert. */
  private List<Sector> secteurs;

  /**
   * Construit un expert municipal.
   *
   * @param nom      nom de l'expert
   * @param prenom   prénom de l'expert
   * @param age      âge de l'expert
   * @param secteurs secteurs dans lesquels l'expert est compétent
   */
  public expert(String nom, String prenom, int age, List<Sector> secteurs) {
    super(nom, prenom, age);
    this.secteurs = secteurs;
  }

  /**
   * Retourne la liste des secteurs pour lesquels cet expert est compétent.
   *
   * @return la liste des secteurs d'expertise
   */
  public List<Sector> getSecteurs() {
    return secteurs;
  }

  /**
   * Affiche l'action simulée de l'expert dans la chaîne de création des projets :
   * la génération d'un titre et d'une description.
   * <p>
   * Cette méthode n'effectue aucun traitement interne ; elle sert uniquement à
   * représenter textuellement le rôle de l'expert.
   * </p>
   */
  @Override
  public void travailler() {
    System.out.println("Créer un projet avec un Titre et une Description");
  }

  /**
   * Attribue un titre, une description et un secteur à un projet.
   * <p>
   * Le fonctionnement repose sur une base prédéfinie de projets types,
   * associant :
   * <ul>
   * <li>un titre,</li>
   * <li>une description,</li>
   * <li>un secteur compatible (SPORT, SANTE, EDUCATION, etc.).</li>
   * </ul>
   *
   * L'expert tire aléatoirement un projet dans cette base, puis vérifie que
   * le secteur associé correspond à l’un de ses secteurs de compétence.
   * Sinon, il recommence jusqu’à obtenir un projet compatible.
   * </p>
   *
   * @param projets le projet à compléter (titre, description, secteur)
   *
   * @throws IllegalArgumentException si {@code projets} est {@code null}
   */
  public void DonnerTitre(projet projets) {

    Map<String, String> Titre_Description = new HashMap<>();
    // --- SECTEUR : SPORT (10 projets) ---
    Titre_Description.put("Marathon local", "Organiser un marathon dans la ville /SPORT");
    Titre_Description.put("Tournoi de football", "Organiser un tournoi interquartiers /SPORT");
    Titre_Description.put("Piste cyclable", "Création d'une piste cyclable sécurisée /SPORT");
    Titre_Description.put("Skatepark urbain", "Construction d'un espace de glisse pour les jeunes /SPORT");
    Titre_Description.put("Piscine olympique", "Rénovation du centre aquatique municipal /SPORT");
    Titre_Description.put("Salle de fitness", "Installation d'une salle de sport municipale /SPORT");
    Titre_Description.put("Parcours santé", "Aménagement d'un parcours sportif en forêt /SPORT");
    Titre_Description.put("Club de tennis", "Construction de deux nouveaux courts de tennis /SPORT");
    Titre_Description.put("Compétition natation", "Organisation des championnats régionaux /SPORT");
    Titre_Description.put("Yoga en plein air", "Séances gratuites de yoga dans le parc /SPORT");

    // --- SECTEUR : SANTÉ (10 projets) ---
    Titre_Description.put("Application santé", "Développer une app pour suivre ses paramètres santé /SANTE");
    Titre_Description.put("Campagne vaccination", "Sensibiliser à la vaccination /SANTE");
    Titre_Description.put("Dépistage gratuit", "Journée de dépistage visuel et auditif /SANTE");
    Titre_Description.put("Maison de santé", "Création d'un pôle médical pluridisciplinaire /SANTE");
    Titre_Description.put("Don du sang", "Organisation d'une grande collecte mobile /SANTE");
    Titre_Description.put("Atelier nutrition", "Cours de cuisine saine pour les seniors /SANTE");
    Titre_Description.put("Prévention obésité", "Programme sportif et nutritionnel pour enfants /SANTE");
    Titre_Description.put("Soutien psychologique", "Permanence d'écoute et de soutien mental /SANTE");
    Titre_Description.put("Formation secourisme", "Initiation aux premiers secours pour les citoyens /SANTE");
    Titre_Description.put("Hôpital de jour", "Extension de l'unité de soins ambulatoires /SANTE");

    // --- SECTEUR : ÉDUCATION (10 projets) ---
    Titre_Description.put("Cours de soutien", "Proposer des cours en ligne pour élèves /EDUCATION");
    Titre_Description.put("Bibliothèque numérique", "Mettre en place une bibliothèque en ligne /EDUCATION");
    Titre_Description.put("Rénovation école", "Travaux d'isolation thermique de l'école primaire /EDUCATION");
    Titre_Description.put("Tablettes scolaires", "Achat de matériel numérique pour les classes /EDUCATION");
    Titre_Description.put("Cantine bio", "Passage au 100% bio et local dans les cantines /EDUCATION");
    Titre_Description.put("Sortie musée", "Financement des sorties culturelles scolaires /EDUCATION");
    Titre_Description.put("Laboratoire sciences", "Équipement du nouveau labo du lycée /EDUCATION");
    Titre_Description.put("Apprentissage code", "Ateliers de programmation pour les enfants /EDUCATION");
    Titre_Description.put("Échange linguistique", "Partenariat avec une école étrangère /EDUCATION");
    Titre_Description.put("Jardin pédagogique", "Création d'un potager dans la cour de l'école /EDUCATION");

    // --- SECTEUR : CULTURE (10 projets) ---
    Titre_Description.put("Festival de musique", "Créer un festival culturel annuel /CULTURE");
    Titre_Description.put("Exposition artistique", "Exposer des œuvres d'art locales /CULTURE");
    Titre_Description.put("Cinéma plein air", "Projections de films dans le parc municipal /CULTURE");
    Titre_Description.put("Musée histoire", "Rénovation du musée d'histoire locale /CULTURE");
    Titre_Description.put("Théâtre municipal", "Soutien à la troupe de théâtre amateur /CULTURE");
    Titre_Description.put("Atelier peinture", "Cours d'arts plastiques ouverts à tous /CULTURE");
    Titre_Description.put("Concert jazz", "Soirée concert sur la place de la mairie /CULTURE");
    Titre_Description.put("Bibliothèque de rue", "Installation de boîtes à livres dans la ville /CULTURE");
    Titre_Description.put("Fête du livre", "Salon annuel des auteurs régionaux /CULTURE");
    Titre_Description.put("Danse folklorique", "Spectacle de danses traditionnelles /CULTURE");

    // --- SECTEUR : ATTRACTIVITÉ ÉCONOMIQUE (10 projets) ---
    Titre_Description.put("Startup économique", "Lancer une startup pour stimuler l'économie /ATT_ECONOMIE");
    Titre_Description.put("Incubateur d'entreprises", "Créer un incubateur pour startups locales /ATT_ECONOMIE");
    Titre_Description.put("Salon de l'emploi", "Forum de recrutement pour les jeunes /ATT_ECONOMIE");
    Titre_Description.put("Espace coworking", "Ouverture d'un tiers-lieu pour télétravailleurs /ATT_ECONOMIE");
    Titre_Description.put("Marché local", "Agrandissement du marché hebdomadaire /ATT_ECONOMIE");
    Titre_Description.put("Aide commerçants", "Subvention pour la rénovation des vitrines /ATT_ECONOMIE");
    Titre_Description.put("Zone industrielle", "Aménagement d'une nouvelle zone d'activité /ATT_ECONOMIE");
    Titre_Description.put("Tourisme vert", "Promotion des sentiers de randonnée /ATT_ECONOMIE");
    Titre_Description.put("Formation pro", "Financement de stages de reconversion /ATT_ECONOMIE");
    Titre_Description.put("Artisanat local", "Boutique éphémère pour les créateurs /ATT_ECONOMIE");

    Random rand = new Random();
    ArrayList<String> titres = new ArrayList<>(Titre_Description.keySet());

    boolean check = true;

    while (check) {

      int index = rand.nextInt(titres.size());
      String titreChoisi = titres.get(index);

      String descriptionAvecSecteur = Titre_Description.get(titreChoisi);
      String[] parts = descriptionAvecSecteur.split("/");

      String description = parts[0].trim();
      String secteur = parts[1].trim();
      Sector secteur2 = Sector.valueOf(secteur);

      // L’expert ne peut attribuer un projet que dans ses secteurs
      if (secteurs.contains(secteur2)) {

        projets.setTitre(titreChoisi);
        projets.setDescription(description);
        projets.setSecteur(secteur2);

        check = false;
      }
    }
  }
}
