package solveur.glouton;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.*;
import sacADos.*;

public class GloutonAjouterSolveurTest {

    private Comparator<Objet> comparateur;

    @BeforeEach
    public void init() {
        comparateur = (a, b) -> {
            int sa = a.getCouts().stream().mapToInt(Integer::intValue).sum();
            int sb = b.getCouts().stream().mapToInt(Integer::intValue).sum();
            return Double.compare(b.getUtilite() / (double) sb,
                                  a.getUtilite() / (double) sa);
        };
    }

    @Test
    public void getObjetTrie_ratioCorrect_ordreRespecte() {
        // Arrange
        Objet o1 = new Objet("A", 10, Arrays.asList(10));  // ratio = 1
        Objet o2 = new Objet("B", 20, Arrays.asList(5));   // ratio = 4

        Sac sac = new Sac(Arrays.asList(100), Arrays.asList(o1, o2));
        GloutonAjouterSolveur solver = new GloutonAjouterSolveur(comparateur, sac);

        // Act
        List<Objet> tri = solver.getObjetTrié();

        // Assert
        assertEquals("B", tri.get(0).getNom());
        assertEquals("A", tri.get(1).getNom());
    }

    @Test
    public void getObjetTrie_unSeulObjet_retourneUniqueObjet() {
        // Arrange
        Objet o = new Objet("A", 10, Arrays.asList(10));
        Sac sac = new Sac(Arrays.asList(100), Arrays.asList(o));
        GloutonAjouterSolveur solver = new GloutonAjouterSolveur(comparateur, sac);

        // Act
        List<Objet> tri = solver.getObjetTrié();

        // Assert
        assertEquals(1, tri.size());
        assertEquals("A", tri.get(0).getNom());
    }
}
