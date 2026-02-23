package sacADos;


import static org.junit.jupiter.api.Assertions.*; 
import java.util.*;
import org.junit.jupiter.api.*;



public class SacTest {

    private Sac sac;
    private Objet o1, o2;

    @BeforeEach
    public void setup() {
        o1 = new Objet("A", 10, Arrays.asList(3, 4, 5));
        o2 = new Objet("B", 20, Arrays.asList(1, 2, 3));
        sac = new Sac(Arrays.asList(10, 10, 10), Arrays.asList(o1, o2));
    }

    // -------------------------------------------------------------
    @Test
    public void sommeCouts_listeVide_retourneZeros() {
        // Arrange
        List<Objet> liste = new ArrayList<>();

        // Act
        List<Integer> res = sac.sommeCouts(liste);

        // Assert
        assertEquals(Arrays.asList(0, 0, 0), res);
    }

    // -------------------------------------------------------------
    @Test
    public void sommeCouts_unObjet_retourneSesCouts() {
        // Arrange
        List<Objet> liste = Arrays.asList(o1);

        // Act
        List<Integer> res = sac.sommeCouts(liste);

        // Assert
        assertEquals(Arrays.asList(3, 4, 5), res);
    }

    // -------------------------------------------------------------
    @Test
    public void sommeCouts_plusieursObjets_additionCorrecte() {
        // Arrange
        List<Objet> liste = Arrays.asList(o1, o2);

        // Act
        List<Integer> res = sac.sommeCouts(liste);

        // Assert
        assertEquals(Arrays.asList(4, 6, 8), res);
    }

    // -------------------------------------------------------------
    @Test
    public void estAdmissible_objetsRespectentBudgets_retourneTrue() {
        // Arrange
        List<Objet> liste = Arrays.asList(o1, o2);

        // Act
        boolean ok = sac.estAdmissible(liste);

        // Assert
        assertTrue(ok);
    }

    // -------------------------------------------------------------
    @Test
    public void estAdmissible_depasseBudget_retourneFalse() {
        // Arrange
        Objet tropCher = new Objet("X", 10, Arrays.asList(20, 0, 0));

        // Act
        boolean ok = sac.estAdmissible(Arrays.asList(tropCher));

        // Assert
        assertFalse(ok);
    }

    @AfterEach
    public void cleanup() {
        sac = null;
        o1 = null;
        o2 = null;
    }
}
