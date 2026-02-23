package sacADos;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.*;
import Equipe_Municipale.*;

public class VersSacADosTest {

    @Test
    public void fromProjetsTypeImpact_unProjet_transformationCorrecte() {
        // Arrange
        projet p = new projet("Test", "Desc", Sector.SPORT, 100, 10, 20, 30);

        // Act
        Sac sac = VersSacADos.fromProjetsTypeImpact(
                Arrays.asList(p), 50, 60, 70);

        Objet o = sac.getObjets().get(0);

        // Assert
        assertEquals("Test", o.getNom());
        assertEquals(100, o.getUtilite());
        assertEquals(Arrays.asList(10, 20, 30), o.getCouts());
        assertEquals(Arrays.asList(50, 60, 70), sac.getBudget());
    }

    @Test
    public void fromProjetsTypeImpact_plusieursProjets_ordreRespecte() {
        // Arrange
        projet p1 = new projet("A", "desc", Sector.SPORT, 10, 1, 2, 3);
        projet p2 = new projet("B", "desc", Sector.CULTURE, 20, 4, 5, 6);

        // Act
        Sac sac = VersSacADos.fromProjetsTypeImpact(
                Arrays.asList(p1, p2), 100, 100, 100);

        // Assert
        assertEquals(2, sac.getObjets().size());
        assertEquals(10, sac.getObjets().get(0).getUtilite());
        assertEquals(20, sac.getObjets().get(1).getUtilite());
    }
}
