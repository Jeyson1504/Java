import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class SistemaEmpleadosGui extends JFrame {

    private int CantidadMaxima = 100; //es el numero maximo registrable de empleados

    // Arreglo en memoria para guardar los empleados registrados durante la sesión
    private final Empleado[] listaEmpleados = new Empleado[CantidadMaxima];
    private int totalRegistrados = 0;//registrados hasta el momento

    // Campos de datos básicos y de tipo de empleado
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtCedula;
    private JTextField txtHijos;
    private JRadioButton rbPorHora;
    private JRadioButton rbTemporal;
    private JRadioButton rbPermanente;
    private ButtonGroup grupoTipo;
    private JTextField txtHoras;
    private JTextField txtFechaIngreso;
    private JTextField txtFechaFin;
    private JTextField txtAntiguedad;

    // Botones y tabla principal
    private JButton btnGuardar;
    private JButton btnLimpiar;
    private JButton btnEliminar;
    private JTable tablaEmpleados;
    private DefaultTableModel modeloTabla;

    public SistemaEmpleadosGui() {
        setTitle("Gestión y Cálculo de Sueldos de Empleados");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        setResizable(false);//creditos: stackoverflow https://stackoverflow.com/questions/18031704/jframe-how-to-disable-window-resizing/18031725

        inicializarComponentes();
        configurarEventos();
        actualizarEstadoCampos();
    }

    private void inicializarComponentes() {
        // Panel superior con los campos del formulario y los botones
        JPanel panelFormulario = new JPanel(new GridLayout(6, 4, 10, 10));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del Empleado"));

        panelFormulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Apellido:"));
        txtApellido = new JTextField();
        panelFormulario.add(txtApellido);

        panelFormulario.add(new JLabel("Cédula:"));
        txtCedula = new JTextField();
        panelFormulario.add(txtCedula);

        panelFormulario.add(new JLabel("Cantidad de Hijos:"));
        txtHijos = new JTextField("0");
        panelFormulario.add(txtHijos);

        panelFormulario.add(new JLabel("Tipo de Empleado:"));
        rbPorHora = new JRadioButton("Por Hora", true);
        rbTemporal = new JRadioButton("Temporal");
        rbPermanente = new JRadioButton("Planta Permanente");

        grupoTipo = new ButtonGroup();
        grupoTipo.add(rbPorHora);
        grupoTipo.add(rbTemporal);
        grupoTipo.add(rbPermanente);

        panelFormulario.add(rbPorHora);
        panelFormulario.add(rbTemporal);
        panelFormulario.add(rbPermanente);

        panelFormulario.add(new JLabel("Horas Trabajadas (Mes):"));
        txtHoras = new JTextField();
        panelFormulario.add(txtHoras);

        panelFormulario.add(new JLabel("Antigüedad (Años):"));
        txtAntiguedad = new JTextField();
        panelFormulario.add(txtAntiguedad);

        panelFormulario.add(new JLabel("Fecha Ingreso (dd/mm/aaaa):"));
        txtFechaIngreso = new JTextField();
        panelFormulario.add(txtFechaIngreso);

        panelFormulario.add(new JLabel("Fecha Fin Contrato:"));
        txtFechaFin = new JTextField();
        panelFormulario.add(txtFechaFin);

        btnGuardar = new JButton("Guardar");
        btnLimpiar = new JButton("Limpiar");
        btnEliminar = new JButton("Eliminar Seleccionado");

        panelFormulario.add(new JLabel(""));
        panelFormulario.add(btnGuardar);
        panelFormulario.add(btnLimpiar);
        panelFormulario.add(btnEliminar);

        add(panelFormulario, BorderLayout.NORTH);

        // Panel central con la tabla de empleados
        String[] columnas = {
            "Cédula",
            "Nombre",
            "Apellido",
            "Hijos",
            "Tipo / Detalle",
            "Sueldo Calculado (Bs.)"
        };
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaEmpleados = new JTable(modeloTabla);
        JScrollPane scrollTabla = new JScrollPane(tablaEmpleados);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("Empleados Registrados"));

        add(scrollTabla, BorderLayout.CENTER);
    }

    private void configurarEventos() {
        // Activa solo los campos que aplican al tipo de empleado elegido
        rbPorHora.addActionListener(e -> actualizarEstadoCampos());
        rbTemporal.addActionListener(e -> actualizarEstadoCampos());
        rbPermanente.addActionListener(e -> actualizarEstadoCampos());

        btnGuardar.addActionListener(e -> guardarEmpleado());
        btnLimpiar.addActionListener(e -> confirmarLimpieza());
        btnEliminar.addActionListener(e -> eliminarEmpleado());
    }

    private void actualizarEstadoCampos() {
        txtHoras.setEnabled(rbPorHora.isSelected());
        txtFechaIngreso.setEnabled(rbTemporal.isSelected());
        txtFechaFin.setEnabled(rbTemporal.isSelected());
        txtAntiguedad.setEnabled(rbPermanente.isSelected());

        //se utiliza la funcion setenabled para activar / desactivar las cajas de texto en base a que opcion se ha seleccionado
    }

    private void confirmarLimpieza() {
        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de limpiar los datos?",
                "Confirmar Limpieza",
                JOptionPane.YES_NO_OPTION
        );
        if (respuesta == JOptionPane.YES_OPTION) {
            limpiarCampos();
        }
    }

    private void guardarEmpleado() {
        //creditos: stackoverflow https://stackoverflow.com/questions/66438632/how-to-verify-in-java-jframe-if-is-form-empty
        if (txtNombre.getText().trim().isEmpty()
                || txtApellido.getText().trim().isEmpty()
                || txtCedula.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Por favor complete los datos básicos (Nombre, Apellido, Cédula).",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Desea guardar la información?",
                "Confirmar Registro",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        if (totalRegistrados >= listaEmpleados.length) {//si la cantidad registrada ya es mayor (o igual) que la cantidad maxima (variable "CantidadMaxima")
            JOptionPane.showMessageDialog(
                    this,
                    "Se alcanzó el límite máximo del arreglo.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            String nombre = txtNombre.getText().trim();
            String apellido = txtApellido.getText().trim();
            String cedula = txtCedula.getText().trim();
            int hijos = Integer.parseInt(txtHijos.getText().trim());//creditos:_ stackoverflow https://es.stackoverflow.com/questions/71346/c%C3%B3mo-convertir-un-string-en-int-en-java

            if (hijos < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "La cantidad de hijos no puede ser negativa.",
                        "Error de Formato",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            Empleado nuevoEmpleado;

            if (rbPorHora.isSelected()) {
                int horas = Integer.parseInt(txtHoras.getText().trim());
                if (horas < 0) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Las horas trabajadas no pueden ser negativas.",
                            "Error de Formato",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                nuevoEmpleado = new EmpleadoPorHora(nombre, apellido, cedula, hijos, horas);
            } else if (rbTemporal.isSelected()) {
                String fIngreso = txtFechaIngreso.getText().trim();
                String fFin = txtFechaFin.getText().trim();
                if (fIngreso.isEmpty() || fFin.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Ingrese ambas fechas del contrato.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                nuevoEmpleado = new EmpleadoTemporal(nombre, apellido, cedula, hijos, fIngreso, fFin);
            } else {
                int antiguedad = Integer.parseInt(txtAntiguedad.getText().trim());
                if (antiguedad < 0) {
                    JOptionPane.showMessageDialog(
                            this,
                            "La antigüedad no puede ser negativa.",
                            "Error de Formato",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                nuevoEmpleado = new EmpleadoPermanente(nombre, apellido, cedula, hijos, antiguedad);
            }

            listaEmpleados[totalRegistrados] = nuevoEmpleado;
            totalRegistrados++;

            actualizarTabla();
            limpiarCampos();
            JOptionPane.showMessageDialog(this, "Datos almacenados correctamente.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Verifique que Hijos, Horas y Antigüedad sean números enteros válidos.",
                    "Error de Formato",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void eliminarEmpleado() {
        int filaSeleccionada = tablaEmpleados.getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un empleado de la tabla para eliminar.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Desea eliminar al empleado seleccionado?",
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == JOptionPane.YES_OPTION) {
            // Corro los elementos hacia la izquierda para no dejar huecos en el arreglo
            for (int i = filaSeleccionada; i < totalRegistrados - 1; i++) {
                listaEmpleados[i] = listaEmpleados[i + 1];
            }
            listaEmpleados[totalRegistrados - 1] = null;
            totalRegistrados--;

            actualizarTabla();
            JOptionPane.showMessageDialog(this, "Empleado eliminado correctamente.");
        }
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (int i = 0; i < totalRegistrados; i++) {
            Empleado emp = listaEmpleados[i];
            Object[] fila = {
                emp.getCedula(),
                emp.getNombre(),
                emp.getApellido(),
                emp.getCantidadHijos(),
                emp.getTipoEmpleado(),
                String.format("%.2f", emp.calcularSueldo())
            };
            modeloTabla.addRow(fila);
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtCedula.setText("");
        txtHijos.setText("0");
        txtHoras.setText("");
        txtFechaIngreso.setText("");
        txtFechaFin.setText("");
        txtAntiguedad.setText("");
        rbPorHora.setSelected(true);
        actualizarEstadoCampos();
        txtNombre.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SistemaEmpleadosGui().setVisible(true));
    }
}