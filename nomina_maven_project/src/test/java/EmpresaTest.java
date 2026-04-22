import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class EmpresaTest {

    @Test
    void empleadosCorrectos() {
        Empresa e = new Empresa();
        e.agregarEmpleado(new EmpleadoPlanta("A","1",20,1000,
                CategoriaEmpleado.JUNIOR,4,4,1,1,1));
        assertNotNull(e.buscarPorDocumento("1"));
    }

    @Test
    void bonificacionJuniorMayorCero() {
        Empleado e = new EmpleadoPlanta("A","1",20,1000,
                CategoriaEmpleado.JUNIOR,4,4,1,1,1);
        assertTrue(e.calcularBonificacionCategoria() > 0);
    }

    @Test
    void salarioNuncaNegativo() {
        Empleado e = new EmpleadoTemporal("A","1",20,
                CategoriaEmpleado.JUNIOR,4,4,1,1);
        assertTrue(e.calcularSalarioNeto() >= 0);
    }

    @Test
    void buscarInexistenteRetornaNull() {
        Empresa e = new Empresa();
        assertNull(e.buscarPorDocumento("999"));
    }

    @Test
    void salarioBaseNegativoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () ->
                new EmpleadoPlanta("A","1",20,-1,
                        CategoriaEmpleado.JUNIOR,4,4,1,1,1));
    }

    @Test
    void empleadosConSalarioMayorA() {
        Empresa e = new Empresa();
        e.agregarEmpleado(new EmpleadoPlanta("A","1",20,1000,
                CategoriaEmpleado.JUNIOR,4,4,1,1,1));
        List<Empleado> lista = e.empleadosConSalarioMayorA(0);
        assertEquals(1, lista.size());
    }

    @Test
    void buscarDocumentoInexistenteNull() {
        Empresa e = new Empresa();
        assertNull(e.buscarPorDocumento("abc"));
    }

    @Test
    void noPermiteDuplicados() {
        Empresa e = new Empresa();
        e.agregarEmpleado(new EmpleadoPlanta("A","1",20,1000,
                CategoriaEmpleado.JUNIOR,4,4,1,1,1));
        assertThrows(IllegalArgumentException.class, () ->
                e.agregarEmpleado(new EmpleadoPlanta("B","1",20,1000,
                        CategoriaEmpleado.JUNIOR,4,4,1,1,1)));
    }

    @Test
    void mayorSalarioCorrecto() {
        Empresa e = new Empresa();
        e.agregarEmpleado(new EmpleadoPlanta("A","1",20,1000,
                CategoriaEmpleado.JUNIOR,4,4,1,1,1));
        assertNotNull(e.mayorSalario());
    }

    @Test
    void temporalMas100Horas() {
        EmpleadoTemporal e = new EmpleadoTemporal("A","1",20,
                CategoriaEmpleado.JUNIOR,4,4,200,1);
        assertTrue(e.calcularSalarioBruto() > 0);
    }
}