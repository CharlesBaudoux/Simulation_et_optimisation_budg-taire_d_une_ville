package Equipe_Municipale;

import java.util.*;

/**
 * Represente l'equipe municipale chargee de generer, completer et valider
 * les projets avant leur intégration dans le problème d’optimisation.
 * <p>
 * Selon le cahier des charges du projet, une équipe municipale est composée :
 * <ul>
 *     <li>d'un {@link Elu} charge d'evaluer le benefice d'un projet ;</li>
 *     <li>de trois évaluateurs spécialisés (économique, social, environnemental)
 *         attribuant les différents coûts associés ;</li>
 *     <li>d’une liste d’experts responsables de nommer et décrire les projets.</li>
 * </ul>
 *
 * <p>
 * L'equipe est egalement responsable de maintenir la liste des projets crees.
 * Ceux-ci pourront ensuite etre convertis en objets pour le probleme du sac
 * à dos multidimensionnel via la classe de transformation adéquate.
 * </p>
 */
public class Equipe_Muni {

    /** L'elu charge d'attribuer le benefice aux projets. */
    private Elu Elue;

    /** Évaluateur spécialisé dans les coûts économiques. */
    private evaluateur EvaluateurEconomique;

    /** Évaluateur spécialisé dans les coûts sociaux. */
    private evaluateur EvaluateurSocial;

    /** Évaluateur spécialisé dans les coûts environnementaux. */
    private evaluateur EvaluateurEnvironnemental;

    /** Liste d’experts responsables d'attribuer un titre et une description. */
    private List<expert> Experts;

    /** Ensemble statique des projets générés par l’équipe municipale. */
    private static List<projet> Projets = new ArrayList<>();


    /**
     * Construit une équipe municipale complète à partir de ses membres.
     * <p>
    * Le constructeur verifie la coherence des specialites des evaluateurs
    * conformement a l'enonce du projet.
     * </p>
     *
    * @param Elue                        l'elu de la municipalite
     * @param EvaluateurEconomique        évaluateur de spécialisation économique
     * @param EvaluateurSocial            évaluateur de spécialisation sociale
     * @param EvaluateurEnvironnemental   évaluateur de spécialisation environnementale
     * @param Experts                     liste des experts disponibles
     *
     * @throws IllegalArgumentException si un membre obligatoire est invalide
     */
    public Equipe_Muni(Elu Elue,
                       evaluateur EvaluateurEconomique,
                       evaluateur EvaluateurSocial,
                       evaluateur EvaluateurEnvironnemental,
                       List<expert> Experts) {

        if (Elue == null) {
            throw new IllegalArgumentException("L'elu ne peut pas etre null");
        }
        if (EvaluateurEconomique == null ||
                EvaluateurEconomique.getSpecialisation() != Specialisation.ECONOMIQUE) {
            throw new IllegalArgumentException("L'évaluateur économique est invalide");
        }
        if (EvaluateurSocial == null ||
                EvaluateurSocial.getSpecialisation() != Specialisation.SOCIAL) {
            throw new IllegalArgumentException("L'évaluateur social est invalide");
        }
        if (EvaluateurEnvironnemental == null ||
                EvaluateurEnvironnemental.getSpecialisation() != Specialisation.ENVIRONNEMENTAL) {
            throw new IllegalArgumentException("L'évaluateur environnemental est invalide");
        }
        if (Experts == null) {
            throw new IllegalArgumentException("La liste d'experts ne peut pas etre null");
        }

        this.Elue = Elue;
        this.EvaluateurEconomique = EvaluateurEconomique;
        this.EvaluateurSocial = EvaluateurSocial;
        this.EvaluateurEnvironnemental = EvaluateurEnvironnemental;
        this.Experts = Experts;
    }

    /**
     * Génère intégralement un projet en appelant successivement :
     * <ul>
     *     <li>l'élu → attribution du bénéfice,</li>
     *     <li>l’évaluateur économique → coût économique,</li>
     *     <li>l’évaluateur social → coût social,</li>
     *     <li>l’évaluateur environnemental → coût environnemental,</li>
     *     <li>un expert choisi aléatoirement → titre du projet.</li>
     * </ul>
     *
     * <p>
     * L'expert s’assure également que le titre généré est unique dans la liste
     * des projets existants, conformément à l’énoncé.
     * </p>
     *
     * @param projet le projet à compléter par l'équipe municipale
     */
    public void Creation_Projets(projet projet) {

        // Attribution du bénéfice et des coûts
        Elue.benefProjet(projet);
        EvaluateurEconomique.coutProjet(projet);
        EvaluateurSocial.coutProjet(projet);
        EvaluateurEnvironnemental.coutProjet(projet);

        // Choix d'un expert pour le titre
        Random rand = new Random();
        expert Expert2 = Experts.get(rand.nextInt(Experts.size()));

        // Liste des titres déjà utilisés
        List<String> liste = new ArrayList<>();
        for (projet P : Projets) {
            liste.add(P.getTitre());
        }

        int check = 1;
        while (check == 1) {
            Expert2.DonnerTitre(projet);

            if (!liste.contains(projet.getTitre())) {
                Projets.add(projet);
                check = 0;
            }
        }
    }
    public static Equipe_Muni creerEquipeInteractive(Scanner scanner) {
        System.out.println("\n--- CONFIGURATION DE L'ÉQUIPE MUNICIPALE ---");

        // --- 1. Saisie de l'Élu ---
        System.out.println(">> Création de l'ÉLU :");
        Elu elu = (Elu) creerTravailleur(scanner, "ELU", null);

        // --- 2. Saisie des Évaluateurs (Types imposés par Equipe_Muni) ---
        System.out.println(">> Création de l'Évaluateur ÉCONOMIQUE :");
        evaluateur evalEco = (evaluateur) creerTravailleur(scanner, "EVAL_ECO", Specialisation.ECONOMIQUE);

        System.out.println(">> Création de l'Évaluateur SOCIAL :");
        evaluateur evalSoc = (evaluateur) creerTravailleur(scanner, "EVAL_SOCIAL", Specialisation.SOCIAL);

        System.out.println(">> Création de l'Évaluateur ENVIRONNEMENTAL :");
        evaluateur evalEnv = (evaluateur) creerTravailleur(scanner, "EVAL_ENV", Specialisation.ENVIRONNEMENTAL);

        // --- 3. Saisie des Experts ---
        List<expert> listeExperts = new ArrayList<>();
        boolean encore = true;
        while (encore) {
            System.out.println(">> Création d'un EXPERT :");
            System.out.print("Nom : "); String nom = scanner.nextLine();
            System.out.print("Prénom : "); String prenom = scanner.nextLine();
            int age = demanderAge(scanner);

            // Choix des secteurs
            List<Sector> secteurs = new ArrayList<>();
            System.out.println("Quels secteurs pour cet expert ? (Entrez les numéros, séparez par virgule ex: 1,3)");
            System.out.println("1. SPORT | 2. SANTE | 3. EDUCATION | 4. CULTURE | 5. ATT_ECONOMIE");
            String choixSec = scanner.nextLine();
            
            if (choixSec.contains("1")) secteurs.add(Sector.SPORT);
            if (choixSec.contains("2")) secteurs.add(Sector.SANTE);
            if (choixSec.contains("3")) secteurs.add(Sector.EDUCATION);
            if (choixSec.contains("4")) secteurs.add(Sector.CULTURE);
            if (choixSec.contains("5")) secteurs.add(Sector.ATT_ECONOMIE);
            
            // Sécurité si aucun secteur valide
            if (secteurs.isEmpty()) secteurs.add(Sector.SPORT); 

            listeExperts.add(new expert(nom, prenom, age, secteurs));

            System.out.print("Ajouter un autre expert ? (o/n) : ");
            if (!scanner.nextLine().equalsIgnoreCase("o")) encore = false;
        }

        return new Equipe_Muni(elu, evalEco, evalSoc, evalEnv, listeExperts);
    }

    // Petite méthode utilitaire pour éviter la répétition du code
    private static Travailleur creerTravailleur(Scanner scanner, String type, Specialisation spe) {
        System.out.print("Nom : ");
        String nom = scanner.nextLine();
        System.out.print("Prénom : ");
        String prenom = scanner.nextLine();
        int age = demanderAge(scanner);

        if (type.equals("ELU")) return new Elu(nom, prenom, age);
        else return new evaluateur(nom, prenom, age, spe);
    }

    private static int demanderAge(Scanner scanner) {
        int age = -1;
        while (age < 18) {
            System.out.print("Age ( minimum 18 ans ) : ");
            try {
                age = Integer.parseInt(scanner.nextLine());
            } catch(Exception e) {}
        }
        return age;
    }

    /**
     * Génère un certain nombre de projets complets.
     * <p>
     * Chaque projet est initialisé via le constructeur vide, puis complété
     * par {@link #Creation_Projets(projet)}.
     * </p>
     *
     * @param x nombre de projets à générer
     * @return la liste complète des projets créés (inclut ceux déjà existants)
     */
    public List<projet> getProjets(int x) {
        for (int i = 0; i < x; i++) {
            projet Mon_Projet = new projet();
            this.Creation_Projets(Mon_Projet);
        }

        return Projets;
    }
}
