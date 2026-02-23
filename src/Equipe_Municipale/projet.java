package Equipe_Municipale;
import java.util.*;

/**
 * Represente un projet municipal avec son titre, sa description, son secteur,
 * son benefice attendu et ses differents couts (economique, social,
 * environnemental).
 */
public class projet {
	private String Titre;
	private String Description;
	private Sector Secteur;
	private int Benefice;
	private int CoutEconomique;
    private int CoutSocial;
    private int CoutEnvironnemental;
    private static List<projet> tousLesProjets = new ArrayList<>();
    
    
    /**
     * Construit un projet complet à partir de tous ses attributs.
     *
     * @param Titre                 titre du projet
     * @param Description           description du projet
     * @param Secteur               secteur auquel appartient le projet
     * @param Benefice              bénéfice estimé du projet
     * @param CoutEconomique        coût économique associé
     * @param CoutSocial            coût social associé
     * @param CoutEnvironnemental   coût environnemental associé
     */
    public projet(String Titre, String Description, Sector Secteur, int Benefice,int CoutEconomique, int CoutSocial, int CoutEnvironnemental) {
        this.Titre = Titre;
        this.Description = Description;
        this.Secteur = Secteur;
        this.Benefice = Benefice;
        this.CoutEconomique = CoutEconomique;
        this.CoutSocial = CoutSocial;
        this.CoutEnvironnemental = CoutEnvironnemental;
    }
    /**
     * Construit un projet vide et l'ajoute à la liste globale des projets
     * connus de l'application.
     * <p>
     * Les champs sont initialisés à des valeurs par défaut (vide ou zéro)
     * et l'instance est enregistrée dans {@code tousLesProjets}.
     * </p>
     */
    public projet() {
        this.Titre = "";
        this.Description = "";
        this.Secteur = null; 
        this.Benefice = 0;
        this.CoutEconomique = 0;
        this.CoutSocial = 0;
        this.CoutEnvironnemental = 0;
        tousLesProjets.add(this);
    }
    
    
    public String getTitre() {
    	return Titre;
    }
    public static List<projet> getTousLesProjets() {
        return tousLesProjets;
    }
    public String getDescription() {
    	return Description;
    }
    public Sector getSecteur() {
    	return Secteur;
    }
    public int getBenefice() {
    	return Benefice;
    }
    public int getCoutEconomique() {
    	return CoutEconomique;
    }
    public int getCoutSocial() {
    	return CoutSocial;
    }
    public int getCoutEnvironnemental() {
    	return CoutEnvironnemental;
    }
    public void setBenefice(int Benefice) {
        this.Benefice = Benefice;
    }
    public void setEconomique(int CoutEconomique) {
        this.CoutEconomique = CoutEconomique;
    }
    public void setSocial(int CoutSocial) {
        this.CoutSocial = CoutSocial;
    }
    public void setEnvironnemental(int CoutEnvironnemental) {
        this.CoutEnvironnemental = CoutEnvironnemental;
    }
    public void setTitre(String Titre) {
        this.Titre = Titre;
    }
    public void setDescription(String Description) {
        this.Description = Description;
    }
    public void setSecteur(Sector Secteur) {
        this.Secteur = Secteur;
    }

}
