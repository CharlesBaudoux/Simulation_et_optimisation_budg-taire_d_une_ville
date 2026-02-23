package Equipe_Municipale;

/**
 * Represente un membre generique de l'equipe municipale.
 * <p>
 * Fournit les informations d'identite communes (nom, prenom, age) et
 * definit l'operation abstraite {@link #travailler()} que chaque
 * sous-classe implémente pour simuler son action particulière.
 * </p>
 */
public abstract class Travailleur {
    protected String nom;
    protected String prenom;
    protected int age;
    
    /**
     * Construit un travailleur avec son identité.
     *
     * @param nom    nom du travailleur
     * @param prenom prénom du travailleur
     * @param age    âge du travailleur
     */
    public Travailleur(String nom, String prenom, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
    }

    public String getNom() { 
        return nom; }
    public String getPrenom() { 
        return prenom; }
    public int getAge() { 
        return age; }
    
    /**
     * Action principale du travailleur.
     * <p>
     * Chaque sous-classe doit implémenter cette méthode pour décrire
     * le comportement simulé du membre (p.ex. évaluer un coût ou donner un titre).
     * </p>
     */
    public abstract void travailler();
    

}
