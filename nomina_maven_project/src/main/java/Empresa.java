import java.util.*;

public class Empresa {
    private List<Empleado> empleados = new ArrayList<>();

    public void agregarEmpleado(Empleado e) {
        if (buscarPorDocumento(e.getDocumento()) != null)
            throw new IllegalArgumentException();
        empleados.add(e);
    }

    public Empleado buscarPorDocumento(String doc) {
        return empleados.stream().filter(e -> e.getDocumento().equals(doc)).findFirst().orElse(null);
    }

    public Empleado mayorSalario() {
        return empleados.stream().max(Comparator.comparing(Empleado::calcularSalarioNeto)).orElse(null);
    }

    public float nominaTotal() {
        return (float) empleados.stream().mapToDouble(Empleado::calcularSalarioNeto).sum();
    }

    public List<Empleado> empleadosConSalarioMayorA(float valor) {
        List<Empleado> lista = new ArrayList<>();
        for (Empleado e : empleados) {
            if (e.calcularSalarioNeto() > valor) lista.add(e);
        }
        return lista;
    }
}