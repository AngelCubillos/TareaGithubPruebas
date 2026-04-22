public class EmpleadoPlanta extends Empleado {
    private int horasExtra;
    private float valorHoraExtra;
    private float auxilioTransporte;

    public EmpleadoPlanta(String nombre, String documento, int edad, float salarioBase,
                          CategoriaEmpleado categoria, float descuentoSalud, float descuentoPension,
                          int horasExtra, float valorHoraExtra, float auxilioTransporte) {
        super(nombre, documento, edad, salarioBase, categoria, descuentoSalud, descuentoPension);
        if (horasExtra < 0) throw new IllegalArgumentException();
        if (valorHoraExtra < 0) throw new IllegalArgumentException();
        this.horasExtra = horasExtra;
        this.valorHoraExtra = valorHoraExtra;
        this.auxilioTransporte = auxilioTransporte;
    }

    public float calcularSalarioBruto() {
        return salarioBase + calcularBonificacionCategoria() +
                (horasExtra * valorHoraExtra) + auxilioTransporte;
    }
}