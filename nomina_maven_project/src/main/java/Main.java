public class Main {
    public static void main(String[] args) {
        Empresa empresa = new Empresa();
        empresa.agregarEmpleado(new EmpleadoPlanta("A","1",20,1000,CategoriaEmpleado.JUNIOR,4,4,10,10,100));
        System.out.println(empresa.nominaTotal());
    }
}