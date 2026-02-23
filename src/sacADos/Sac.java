package sacADos;

import java.util.*;

/**
 * Représente une instance du problème du sac à dos multidimensionnel.
 * <p>
 * Contient la dimension (nombre de contraintes), les budgets par dimension
 * et la liste d'objets candidate.
 * </p>
 */
public class Sac {
	private int dimension;
	private List<Integer> budget;
	private List<Objet> objets;
    
	/**
	 * Construit un sac à dos avec les budgets et la liste d'objets fournis.
	 *
	 * @param budget liste des budgets par dimension
	 * @param objets liste des objets disponibles
	 */
	public Sac(List<Integer> budget, List<Objet> objets) {
		this.dimension=budget.size();
		this.budget=budget;
		this.objets=objets;
	}
	public List<Integer> getBudget(){
        
		return budget;
	}
	public List<Objet> getObjets(){
		return objets;
	}
	public int getDimension() {
		return dimension;
	}
    
	/**
	 * Calcule la somme des coûts par dimension pour une liste d'objets.
	 *
	 * @param liste liste d'objets dont on somme les coûts
	 * @return liste des totaux de coûts par dimension
	 */
	public List<Integer> sommeCouts(List<Objet> liste) {
		List<Integer> totaux = new ArrayList<>();
		for (int i = 0; i < dimension; i++) {
			totaux.add(0);
		}

		for (Objet o : liste) {
			for (int d = 0; d < dimension; d++) {
				totaux.set(d, totaux.get(d) + o.getCouts().get(d));
			}
		}
		return totaux;
	}
    
	/**
	 * Indique si la liste d'objets respecte les budgets du sac.
	 *
	 * @param liste liste d'objets à tester
	 * @return {@code true} si la combinaison est admissible, {@code false} sinon
	 */
	public boolean estAdmissible(List<Objet> liste) {
		List<Integer> totaux = sommeCouts(liste);
		for (int d = 0; d < dimension; d++) {
			if (totaux.get(d) > budget.get(d)) {
				return false;
			}
		}
		return true;
	}

}
