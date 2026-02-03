package joserubio0.tienda2026;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author 1dawd29
 */
public class MetodosAuxTest {
    
    public MetodosAuxTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test para esInt
     */
    @Test
    public void testEsInt() {
        assertTrue(MetodosAux.esInt("5"));
        assertTrue(MetodosAux.esInt("-5"));
        assertFalse(MetodosAux.esInt("5.5"));
        assertFalse(MetodosAux.esInt("asasd"));
        
    }

    /**
     * Test para esDouble
     */
    @Test
    public void testEsDouble() {
        assertFalse(MetodosAux.esInt("5"));
        assertFalse(MetodosAux.esInt("-5"));
        assertTrue(MetodosAux.esInt("5.5"));
        assertFalse(MetodosAux.esInt("asasd"));
        
    }

    /**
     * Test para validarDNI
     */
    @Test
    public void testValidarDNI() {
        assertTrue(MetodosAux.esInt("80580845t"));
        assertTrue(MetodosAux.esInt("36347775r"));
        assertFalse(MetodosAux.esInt("36347775a"));
        assertFalse(MetodosAux.esInt("80597655y"));

    }

    /**
     * Test para calcularLetraDNI
     */
    @Test
    public void testCalcularLetraDNI() {

    }
    
}
