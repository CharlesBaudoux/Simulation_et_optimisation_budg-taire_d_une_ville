package Main_Lancement;

import java.util.*; 
import javax.swing.JOptionPane; // L'import magique pour les popups
import Equipe_Municipale.*;
import sacADos.*;
import sacADos.Objet;
import sacADos.VersSacADos;
import solveur.glouton.*;
import sol_HillClimping.*;

/**
 * Point d'entrée principal de l'application de démonstration.
 * <p>
 * Propose un menu interactif pour générer des projets, construire des instances
 * de sac à dos (par budget ou par secteur) et exécuter plusieurs solveurs
 * heuristiques (gloutons, hill climbing).
 * </p>
 */
public class Main {

    /**
     * Lance l'interface textuelle interactive.
     *
     * @param args paramètres de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in); // Conservé pour la signature des méthodes

        // =========================================================
        //          INITIALISATION DE L'EQUIPE (CHOIX)
        // =========================================================
        Equipe_Muni trueEquipe;

        System.out.println("Voulez-vous configurer l'équipe manuellement ? (o/n)");
        // POPUP JAVA :
        String choixCreation = JOptionPane.showInputDialog(null, 
                "Voulez-vous configurer l'équipe manuellement ? (o/n)", 
                "Configuration", JOptionPane.QUESTION_MESSAGE);
        
        if (choixCreation == null) choixCreation = "n"; // Sécurité si on clique sur Annuler
        choixCreation = choixCreation.trim();
        System.out.println("> " + choixCreation); // On écrit la réponse dans le terminal pour l'historique

        if (choixCreation.equalsIgnoreCase("o")) {
            // --- OPTION 1 : Création Manuelle (Appel à votre méthode dans Equipe_Muni) ---
            trueEquipe = Equipe_Muni.creerEquipeInteractive(scanner);
            
        } else {
            // --- OPTION 2 : Génération Automatique (Par défaut) ---
            System.out.println(">> Chargement de l'équipe par défaut...");
            
            List<Sector> secteursExpert1 = Arrays.asList(Sector.SPORT, Sector.SANTE);
            List<Sector> secteursExpert2 = Arrays.asList(Sector.EDUCATION, Sector.CULTURE, Sector.ATT_ECONOMIE);

            expert charles = new expert("Baudoux","Charles",20, secteursExpert1);
            expert eliot = new expert("Cassidy","Eliot",20, secteursExpert2);
            List<expert> listeExperts = Arrays.asList(charles, eliot);

            evaluateur akash = new evaluateur("Nada","Akash",20, Specialisation.ECONOMIQUE);
            evaluateur amine = new evaluateur("Bakir","Amine",20, Specialisation.SOCIAL);
            evaluateur glory = new evaluateur("Abidjan","Glory",20, Specialisation.ENVIRONNEMENTAL);

            Elu danvy = new Elu("Li","Danvy",20);

            trueEquipe = new Equipe_Muni(danvy, akash, amine, glory, listeExperts);
        }


        // ==== AFFICHAGE EQUIPE (Pour vérifier) ====
        System.out.println("\n========== EQUIPE MUNICIPALE EN PLACE ==========");
        System.out.println("Equipe prête à générer des projets.");
        System.out.println("================================================\n");


        // ======== MENU INTERACTIF =========
        int choix = -1;
        List<projet> tousLesProjets = new ArrayList<>();
        Sac sacDim = null;

        while (choix != 0) {

            System.out.println("\n=========== MENU PRINCIPAL ===========");
            System.out.println("--- GESTION DES PROJETS ---");
            System.out.println("1. Générer et afficher les projets");
            System.out.println("2. Ajouter manuellement un projet");
            System.out.println("--- CRÉATION DU PROBLÈME (SAC) ---");
            System.out.println("3. Créer un SAC avec Budget Eco/Social/Enviro ");
            System.out.println("4. Créer un SAC avec Budget Secteur");
            System.out.println("5. Créer un sac depuis un fichier");
            System.out.println("--- RÉSOLUTION ---");
            System.out.println("6. Glouton Ajouter (True Value)");
            System.out.println("7. Glouton Retrait + Ajout (Sans FMax)");
            System.out.println("8. Glouton Retrait + Ajout (Avec FMax)");
            System.out.println("9. Glouton Retrait Dynamique (F_nv)");
            System.out.println("10. Hill Climbing");
            System.out.println("------------------");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            try {
                // POPUP JAVA :
                String saisieMenu = JOptionPane.showInputDialog(null, 
                        "Votre choix (0 pour quitter) :", 
                        "Menu Principal", JOptionPane.QUESTION_MESSAGE);
                
                if (saisieMenu == null) {
                    choix = 0; // Quitter si l'utilisateur clique sur Annuler
                } else {
                    choix = Integer.parseInt(saisieMenu.trim());
                }
                System.out.println(choix); // Afficher le choix dans le terminal
                
            } catch (Exception e) {
                System.out.println("Choix invalide !");
                JOptionPane.showMessageDialog(null, "Choix invalide ! Veuillez entrer un numéro.", "Erreur", JOptionPane.ERROR_MESSAGE);
                continue;
            }

            switch (choix) {

                // ==========================================================
                //                 GESTION DES PROJETS
                // ==========================================================
                
                case 1: // Génération automatique
                    int nbProj = -1;
                    while (nbProj < 1 || nbProj > 10) {
                        System.out.print("Combien de projets générer ? (1 à 10) : ");
                        try {
                            // POPUP JAVA :
                            String sNbProj = JOptionPane.showInputDialog(null, "Combien de projets générer ? (1 à 10) :", "Génération", JOptionPane.QUESTION_MESSAGE);
                            if (sNbProj == null) sNbProj = "-1";
                            nbProj = Integer.parseInt(sNbProj.trim());
                            System.out.println(nbProj);
                        } catch (Exception e) {
                            nbProj = -1;
                        }
                        if (nbProj < 1 || nbProj > 10) {
                            System.out.println("Veuillez entrer un nombre entre 1 et 10.");
                            JOptionPane.showMessageDialog(null, "Veuillez entrer un nombre entre 1 et 10.", "Erreur", JOptionPane.WARNING_MESSAGE);
                        }
                    }

                    tousLesProjets = trueEquipe.getProjets(nbProj);
                    System.out.println("========== LISTE DES PROJETS ==========\n");
                    afficherListeProjets(tousLesProjets);
                    break;

                case 2: // Ajouter manuellement
                    projet p = ajouterProjetManuel(scanner);
                    tousLesProjets.add(p);
                    System.out.println("\nProjet ajouté avec succès !");
                    JOptionPane.showMessageDialog(null, "Projet ajouté avec succès !", "Succès", JOptionPane.INFORMATION_MESSAGE);
                    break;

                // ==========================================================
                //                 CRÉATION DU SAC
                // ==========================================================

                case 3: // SAC IMPACT (3 budgets)
                    if (tousLesProjets.isEmpty()) {
                        System.out.println("Veuillez d'abord générer ou ajouter des projets (option 1 ou 2).");
                        JOptionPane.showMessageDialog(null, "Veuillez d'abord générer ou ajouter des projets.", "Attention", JOptionPane.WARNING_MESSAGE);
                        break;
                    }

                    int budgetEco = -1, budgetSocial = -1, budgetEnv = -1;

                    // --- Saisies robustes ---
                    budgetEco = demanderBudget(scanner, "Budget économique");
                    budgetSocial = demanderBudget(scanner, "Budget social");
                    budgetEnv = demanderBudget(scanner, "Budget environnemental");

                    // --- Création du sac ---
                    sacDim = VersSacADos.fromProjetsTypeImpact(
                            tousLesProjets,
                            budgetEco,
                            budgetSocial,
                            budgetEnv
                    );

                    System.out.println("\n========== SAC IMPACT ==========");
                    afficherSac(sacDim);
                    break;

                case 4: // SAC PAR SECTEUR (5 budgets)
                    if (tousLesProjets.isEmpty()) {
                        System.out.println("Veuillez d'abord générer ou ajouter des projets (option 1 ou 2).");
                        JOptionPane.showMessageDialog(null, "Veuillez d'abord générer ou ajouter des projets.", "Attention", JOptionPane.WARNING_MESSAGE);
                        break;
                    }

                    System.out.println("\n===== Création du SAC PAR SECTEUR =====");
                    Map<Sector, Integer> budgetsSecteurs = new HashMap<>();

                    budgetsSecteurs.put(Sector.SPORT, demanderBudget(scanner, "Budget SPORT"));
                    budgetsSecteurs.put(Sector.SANTE, demanderBudget(scanner, "Budget SANTÉ"));
                    budgetsSecteurs.put(Sector.EDUCATION, demanderBudget(scanner, "Budget ÉDUCATION"));
                    budgetsSecteurs.put(Sector.CULTURE, demanderBudget(scanner, "Budget CULTURE"));
                    budgetsSecteurs.put(Sector.ATT_ECONOMIE, demanderBudget(scanner, "Budget ATTRACTIVITÉ ÉCONOMIQUE"));

                    sacDim = VersSacADos.fromProjetsParSecteur(tousLesProjets, budgetsSecteurs);

                    System.out.println("\n========== SAC SECTEUR ==========");
                    afficherSac(sacDim);
                    break;

                case 5: // SAC DEPUIS FICHIER
                    System.out.print("Chemin du fichier : (ex: OR5x100\\OR5x100-0.25_1.dat) : ");
                    // POPUP JAVA :
                    String fichier = JOptionPane.showInputDialog(null, "Chemin du fichier :", "Import Fichier", JOptionPane.QUESTION_MESSAGE);
                    if (fichier == null) break;
                    System.out.println(fichier);

                    sacDim = VersSacADos.fromFile(fichier);

                    if (sacDim != null) {
                        System.out.println("\n===== INSTANCE FICHIER IMPORTÉE =====");
                        System.out.println("Objets : " + sacDim.getObjets().size() + " | Contraintes : " + sacDim.getDimension());
                        System.out.println("Budgets : " + sacDim.getBudget());
                        System.out.println("---------------------------------------\n");
                        JOptionPane.showMessageDialog(null, "Instance importée avec succès !", "Succès", JOptionPane.INFORMATION_MESSAGE);
                    }
                    break;

                // ==========================================================
                //                 RÉSOLUTION (SOLVEURS)
                // ==========================================================
                // ... (Les codes des cases 6 à 10 restent identiques)

                case 6: 
                    if (sacDim == null) {
                        System.out.println("Veuillez d'abord créer un sac (options 3, 4 ou 5).");
                        break;
                    }
                    Comparator<Objet> comparateurTrueValue = (a,b) ->
                            Double.compare((double)b.getUtilite()/b.getCouts().stream().mapToInt(Integer::intValue).sum(),
                                            (double)a.getUtilite()/a.getCouts().stream().mapToInt(Integer::intValue).sum());

                    System.out.println("\n========== GLOUTON AJOUTER (TrueValue) ==========");
                    GloutonAjouterSolveur solverAjouter = new GloutonAjouterSolveur(comparateurTrueValue, sacDim);
                    afficherSolutionTable(solverAjouter.resoudre());
                    break;

                case 7: 
                    if (sacDim == null) {
                        System.out.println("Veuillez d'abord créer un sac.");
                        break;
                    }
                    Comparator<Objet> comparateurTrueValueAjout = (a,b) ->
                    		Double.compare((double)b.getUtilite()/b.getCouts().stream().mapToInt(Integer::intValue).sum(),
                                    (double)a.getUtilite()/a.getCouts().stream().mapToInt(Integer::intValue).sum());

                    Comparator<Objet> comparateurTrueValueRetrait = (a,b) ->
                            Double.compare((double)a.getUtilite()/a.getCouts().stream().mapToInt(Integer::intValue).sum(),
                                            (double)b.getUtilite()/b.getCouts().stream().mapToInt(Integer::intValue).sum());

                    System.out.println("\n========== GLOUTON RETRAIT (TrueValue) ==========");
                    GloutonRetraitSolver solverSansFMax = new GloutonRetraitSolver(comparateurTrueValueRetrait, comparateurTrueValueAjout, sacDim);
                    afficherSolutionTable(solverSansFMax.resoudre());
                    break;

                case 8: 
                    if (sacDim == null) {
                        System.out.println("Veuillez d'abord créer un sac.");
                        break;
                    }

                    Comparator<Objet> comparateurFMax = (a,b) ->
                            Double.compare((double)b.getUtilite()/Collections.max(b.getCouts()),
                                            (double)a.getUtilite()/Collections.max(a.getCouts()));

                    Comparator<Objet> comparateurFMaxRetrait = (a,b) ->
                            Double.compare((double)a.getUtilite()/Collections.max(a.getCouts()),
                                            (double)b.getUtilite()/Collections.max(b.getCouts()));

                    System.out.println("\n========== GLOUTON RETRAIT (FMax) ==========");
                    GloutonRetraitSolver solverAvecFMax = new GloutonRetraitSolver(comparateurFMaxRetrait, comparateurFMax, sacDim);
                    afficherSolutionTable(solverAvecFMax.resoudre());
                    break;
                    
                
                case 9: 
                    if (sacDim == null) {
                        System.out.println("Veuillez d'abord créer un sac.");
                        break;
                    }

                    Comparator<Objet> compAjoutStandard = (a, b) -> {
                        double r1 = (double) a.getUtilite() / a.getCouts().stream().mapToInt(Integer::intValue).sum();
                        double r2 = (double) b.getUtilite() / b.getCouts().stream().mapToInt(Integer::intValue).sum();
                        return Double.compare(r2, r1); 
                    };

                    System.out.println("\n========== GLOUTON RETRAIT DYNAMIQUE (F_nv) ==========");
                    GloutonRetraitNvSolver solverNv = new GloutonRetraitNvSolver(sacDim, compAjoutStandard);
                    afficherSolutionTable(solverNv.resoudre());
                    break;

                case 10: 
                    if (sacDim == null) {
                        System.out.println("Veuillez d'abord créer un sac.");
                        break;
                    }

                    Comparator<Objet> compHill = (a,b) ->
                            Double.compare((double)b.getUtilite()/b.getCouts().stream().mapToInt(Integer::intValue).sum(),
                                            (double)a.getUtilite()/a.getCouts().stream().mapToInt(Integer::intValue).sum());

                    Comparator<Objet> compHillRetrait = (a,b) ->
                            Double.compare((double)a.getUtilite()/a.getCouts().stream().mapToInt(Integer::intValue).sum(),
                                            (double)b.getUtilite()/b.getCouts().stream().mapToInt(Integer::intValue).sum());

                    System.out.println("\n========== HILL CLIMBING ==========");
                    Hill_climping hill = new Hill_climping(
                            compHill,
                            sacDim,
                            2,
                            5,
                            TypeInitialisation.AJOUT,
                            compHillRetrait
                    );
                    afficherSolutionTable(hill.resoudre());
                    break;

                case 0:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }
        }

        scanner.close();
    }



    // =======================================================
    //          FONCTIONS UTILITAIRE D'AFFICHAGE
    // =======================================================

    public static void afficherListeProjets(List<projet> projets) {
        if (projets.isEmpty()) {
            System.out.println("Aucun projet dans la liste.");
            return;
        }
        for (projet p : projets) {
            System.out.println("Titre : " + p.getTitre());
            System.out.println("Description : " + p.getDescription());
            System.out.println("Secteur : " + p.getSecteur());
            System.out.println("Benefice : " + p.getBenefice() +"€");
            System.out.println("Cout economique : " + p.getCoutEconomique() + "€");
            System.out.println("Cout social : " + p.getCoutSocial()+"€");
            System.out.println("Cout environnemental : " + p.getCoutEnvironnemental()+"€");
            System.out.println("---------------------------------------\n");
        }
    }

    public static void afficherSolutionTable(List<Objet> sol) {
        if(sol.isEmpty()) {
            System.out.println("Aucun objet sélectionné ou solution vide.\n");
            return;
        }
        int totalUtilite = 0;
        System.out.printf("%-25s | %-7s | %-15s%n", "Nom", "Utilité", "Coûts");
        System.out.println("-------------------------------------------------------");
        for(Objet o : sol) {
            System.out.printf("%-25s | %-7d | %-15s%n", o.getNom(), o.getUtilite(), o.getCouts());
            totalUtilite += o.getUtilite();
        }
        System.out.println("-------------------------------------------------------");
        System.out.println("UTILITÉ TOTALE : " + totalUtilite + "\n");
    }

    public static void afficherSac(Sac sac) {
        System.out.println("Budgets : " + sac.getBudget());
        System.out.println("Objets candidats (" + sac.getObjets().size() + ") :");
        for (int i = 0; i < Math.min(10, sac.getObjets().size()); i++) {
             Objet o = sac.getObjets().get(i);
             System.out.println(" - " + o.getNom() + " | U=" + o.getUtilite() + " | C=" + o.getCouts());
        }
        if (sac.getObjets().size() > 10) System.out.println("... (+ " + (sac.getObjets().size()-10) + " autres)");
        System.out.println("---------------------------------------\n");
    }


    // =======================================================
    //          AJOUT MANUEL DE PROJET
    // =======================================================

    public static projet ajouterProjetManuel(Scanner scanner) {
        System.out.println("\n===== AJOUT MANUEL D’UN PROJET =====");
        
        // POPUP JAVA :
        String titre = JOptionPane.showInputDialog(null, "Titre du projet :", "Nouveau Projet", JOptionPane.QUESTION_MESSAGE);
        if (titre == null) titre = "Sans Titre";
        System.out.println("Titre : " + titre);
        
        String desc = JOptionPane.showInputDialog(null, "Description :", "Nouveau Projet", JOptionPane.QUESTION_MESSAGE);
        if (desc == null) desc = "";
        System.out.println("Description : " + desc);

        Sector secteur = null;
        while (secteur == null) {
            System.out.println("Choisissez un secteur (SPORT, SANTE, EDUCATION, CULTURE, ATT_ECONOMIE) :");
            String choix = JOptionPane.showInputDialog(null, "Choisissez un secteur :\n(SPORT, SANTE, EDUCATION, CULTURE, ATT_ECONOMIE)", "Nouveau Projet", JOptionPane.QUESTION_MESSAGE);
            if (choix == null) choix = "SPORT"; // Valeur par défaut si annulation
            
            choix = choix.trim().toUpperCase();
            System.out.println(choix);
            try {
                secteur = Sector.valueOf(choix);
            } catch (Exception e) {
                System.out.println("Secteur invalide !");
                JOptionPane.showMessageDialog(null, "Secteur invalide !", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
        
        int benef = demanderBudget(scanner, "Bénéfice");
        int ce = demanderBudget(scanner, "Coût économique");
        int cs = demanderBudget(scanner, "Coût social");
        int cen = demanderBudget(scanner, "Coût environnemental");

        return new projet(titre, desc, secteur, benef, ce, cs, cen);
    }

    public static int demanderBudget(Scanner scanner, String label) {
        int val = -1;
        while (val < 0) {
            System.out.print(label + " : ");
            try {
                // POPUP JAVA :
                String saisie = JOptionPane.showInputDialog(null, label + " :", "Saisie de Valeur", JOptionPane.QUESTION_MESSAGE);
                if (saisie == null) {
                    System.out.println("0 (Annulé)");
                    return 0; // On retourne 0 si l'utilisateur annule
                }
                
                val = Integer.parseInt(saisie.trim());
                System.out.println(val);
                
                if (val < 0) {
                    System.out.println("Veuillez entrer un nombre positif.");
                    JOptionPane.showMessageDialog(null, "Veuillez entrer un nombre positif.", "Erreur", JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception e) {
                System.out.println("Entrée invalide. Veuillez entrer un entier positif.");
                JOptionPane.showMessageDialog(null, "Entrée invalide. Veuillez entrer un entier positif.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
        return val;
    }

}