package sol_HillClimping;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;
import sacADos.*;
import sol_HillClimping.*;
import solveur.glouton.*;

public class HillClimpingTest {

    private Comparator<Objet> comp =
        (a, b) -> Integer.compare(b.getUtilite(), a.getUtilite());

    @Test
    public void resoudre_amelioreSolution_meilleureSolutionTrouvee() {
        // Arrange
        Objet o1 = new Objet("A", 10, Arrays.asList(5));
        Objet o2 = new Objet("B", 30, Arrays.asList(5)); // meilleur
        Sac sac = new Sac(Arrays.asList(9), Arrays.asList(o1, o2));

        Hill_climping hill = new Hill_climping(
                comp, sac, 1, 10, TypeInitialisation.AJOUT, comp);

        // Act
        List<Objet> sol = hill.resoudre();

        // Assert
        assertEquals(1, sol.size());
        assertEquals("B", sol.get(0).getNom());
    }
}
