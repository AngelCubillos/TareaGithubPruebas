import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoTemporalTest {

    @Test
    void salarioNetoNoCero() {
        EmpleadoTemporal e = new EmpleadoTemporal("Luis","2",25,
                CategoriaEmpleado.JUNIOR,4,4,10,50);
        assertTrue(e.calcularSalarioNeto() > 0);
    }

    @Test
    void salarioMayorACeroValido() {
        EmpleadoTemporal e = new EmpleadoTemporal("Luis","3",25,
                CategoriaEmpleado.JUNIOR,4,4,5,100);
        assertTrue(e.calcularSalarioNeto() > 0);
    }
}