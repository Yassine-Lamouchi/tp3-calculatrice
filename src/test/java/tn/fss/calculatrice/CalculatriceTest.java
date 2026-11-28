package tn.fss.calculatrice;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CalculatriceTest {
    private final Calculatrice c = new Calculatrice();
    @Test void quatreOperations() {
        assertEquals  (8, c.addition(5, 3));
        assertEquals  (2, c.soustraction(5, 3));
        assertEquals  (15, c.multiplication(5, 3));
        assertEquals  (2.5, c.division(5, 2));
    }
    @Test void divisionParZero() { assertThrows(IllegalArgumentException.class, () -> c.division(5, 0)); }
}
