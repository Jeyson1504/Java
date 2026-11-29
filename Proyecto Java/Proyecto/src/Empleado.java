public abstract class Empleado {
    protected String nombre;
    protected String apellido;
    protected String cedula;
    protected int cantidadHijos;

    public Empleado(String nombre, String apellido, String cedula, int cantidadHijos) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.cantidadHijos = cantidadHijos;
    }

    // Cada tipo de empleado calcula su sueldo con su propia fórmula
    public abstract double calcularSueldo();

    // Texto descriptivo para mostrar en la columna de tipo/detalle
    public abstract String getTipoEmpleado();

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCedula() {
        return cedula;
    }

    public int getCantidadHijos() {
        return cantidadHijos;
    }
}