package solveur.glouton;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;
import sacADos.*;

public class GloutonRetraitSolveurTest {

    private Comparator<Objet> compAdd =
        (a, b) -> Integer.compare(b.getUtilite(), a.getUtilite());

    private Comparator<Objet> compRemove =
        (a, b) -> Integer.compare(a.getUtilite(), b.getUtilite());

    @Test
    public void resoudre_depasseBudget_retraitEffectue() {
        // Arrange
        Objet o1 = new Objet("A", 10, Arrays.asList(20));
        Objet o2 = new Objet("B", 5, Arrays.asList(5));

        Sac sac = new Sac(Arrays.asList(10), Arrays.asList(o1, o2));
        GloutonRetraitSolver solver = new GloutonRetraitSolver(compRemove, compAdd, sac);

        // Act
        List<Objet> sol = solver.resoudre();

        // Assert
        assertEquals(1, sol.size());
        assertEquals("B", sol.get(0).getNom());
    }

    @Test
    public void resoudre_aucuneSolutionPossible_retourneVide() {
        // Arrange
        Objet o = new Objet("A", 10, Arrays.asList(100));
        Sac sac = new Sac(Arrays.asList(10), Arrays.asList(o));
        GloutonRetraitSolver solver = new GloutonRetraitSolver(compRemove, compAdd, sac);

        // Act
        List<Objet> sol = solver.resoudre();

        // Assert
        assertTrue(sol.isEmpty());
    }
}
