public class EmpleadoTiempoCompleto extends Empleado {
    private double bonoMensual;

    public EmpleadoTiempoCompleto(String nombre, String id, double salarioBase, double bonoMensual) {
        super(nombre, id, salarioBase);
        this.bonoMensual = bonoMensual;
    }

    @Override
    public double calcularPago() {
        return super.calcularPago() + bonoMensual;
    }

    public void reportarBeneficios() {
        System.out.println(nombre + " tiene derecho a seguro de gastos médicos mayores.");
    }
}
