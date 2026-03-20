import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    Calculadora calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new Calculadora();
    }

    @Test
    void sumaEntera() {
        assertEquals(5, calculadora.sumaEntera(2, 3));
        assertEquals(-2, calculadora.sumaEntera(2, -4));
        assertEquals(0, calculadora.sumaEntera(0, 0));
    }
}