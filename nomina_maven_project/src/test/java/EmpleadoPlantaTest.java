import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoPlantaTest {

    @Test
    void salarioMayorBase() {
        EmpleadoPlanta e = new EmpleadoPlanta("A","1",20,1000,
                CategoriaEmpleado.JUNIOR,4,4,10,10,100);
        assertTrue(e.calcularSalarioNeto() > 1000);
    }
}