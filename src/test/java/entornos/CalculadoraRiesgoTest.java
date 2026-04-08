package entornos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class CalculadoraRiesgoTest {
    CalculadoraRiesgo calc = new CalculadoraRiesgo();

    @Test
    void testEdadNegativa() {
        assertEquals("Error", calc.evaluarEdad(-5));
    }

    @Test
    void testAdulto() {
        assertEquals("Adulto", calc.evaluarEdad(25));
    }
    
    // Test para el caso "Senior"
    @Test
    void testSenior() {
        assertEquals("Senior", calc.evaluarEdad(70));
    }

    // Test para el límite de 18 años
    @Test
    void testLimite18() {
        // Según la lógica: if (edad < 18) es Joven. 
        // Por tanto, 18 exactos debe ser "Adulto"
        assertEquals("Adulto", calc.evaluarEdad(18));
    }
}