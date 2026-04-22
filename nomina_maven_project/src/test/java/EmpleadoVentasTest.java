import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoVentasTest {

    @Test
    void salarioBrutoVentasCorrecto() {
        EmpleadoVentas e = new EmpleadoVentas("Ana","1",25,1000,
                CategoriaEmpleado.JUNIOR,4,4,1000,10);
        float esperado = 1000 + (1000 * 0.05f) + (1000 * 0.10f);
        assertEquals(esperado, e.calcularSalarioBruto());
    }
}