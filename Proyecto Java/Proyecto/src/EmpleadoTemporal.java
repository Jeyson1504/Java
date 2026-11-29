public class EmpleadoTemporal extends Empleado {
    private String fechaIngreso;
    private String fechaFinContrato;

    public EmpleadoTemporal(
            String nombre,
            String apellido,
            String cedula,
            int cantidadHijos,
            String fechaIngreso,
            String fechaFinContrato) {
        super(nombre, apellido, cedula, cantidadHijos);
        this.fechaIngreso = fechaIngreso;
        this.fechaFinContrato = fechaFinContrato;
    }

    @Override
    public double calcularSueldo() {
        // Base de 18.000 Bs. más 1.000 Bs. por cada hijo
        return 18000.0 + (cantidadHijos * 1000.0);
    }

    @Override
    public String getTipoEmpleado() {
        return "Temporal (" + fechaIngreso + " a " + fechaFinContrato + ")";
    }
}

//empleados temporales