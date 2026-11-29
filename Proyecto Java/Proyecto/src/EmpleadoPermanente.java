public class EmpleadoPermanente extends Empleado {
    private int antiguedadAnios;

    public EmpleadoPermanente(String nombre, String apellido, String cedula, int cantidadHijos, int antiguedadAnios) {
        super(nombre, apellido, cedula, cantidadHijos);
        this.antiguedadAnios = antiguedadAnios;
    }

    @Override
    public double calcularSueldo() {
        // Base de 20.000 Bs. + 1.000 Bs. por hijo + 1.000 Bs. por año de antigüedad
        return 20000.0 + (cantidadHijos * 1000.0) + (antiguedadAnios * 1000.0);
    }

    @Override
    public String getTipoEmpleado() {
        return "Permanente (" + antiguedadAnios + " años)";
    }
}