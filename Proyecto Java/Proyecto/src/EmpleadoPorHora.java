public class EmpleadoPorHora extends Empleado {
    private int horasTrabajadas;

    public EmpleadoPorHora(String nombre, String apellido, String cedula, int cantidadHijos, int horasTrabajadas) {
        super(nombre, apellido, cedula, cantidadHijos);
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double calcularSueldo() {
        // 100 Bs. por cada hora trabajada en el mes
        return horasTrabajadas * 100.0;
    }

    @Override
    public String getTipoEmpleado() {
        return "Por Hora (" + horasTrabajadas + " hrs)";
    }
}