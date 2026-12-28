package proyecto_final;
 
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;
import java.time.LocalDate;

/**
 * Representa los datos personales de un estudiante
 * registrado en el sistema de control del comedor universitario.
 *
 * @author Marx Rider Yura Sanchez
 * @version 1.0
 */ 
class Estudiante {
    String codigo, nombres, carrera;
    
    /**
     * Constructor de la clase Estudiante.
     *
     * @param codigo código de identificación del estudiante
     * @param nombres nombres y apellidos del estudiante
     * @param carrera carrera profesional del estudiante
     */
    Estudiante(String codigo, String nombres, String carrera) {
        this.codigo = codigo;
        this.nombres = nombres;
        this.carrera = carrera;
    }
}
/**
 * Sistema de Control de Comedor Universitario.
 * Permite registrar estudiantes, controlar sus consumos,
 * consultar registros y almacenar información mediante archivos.
 *
 * @author Marx Rider Yura Sanchez
 * @version 1.0
 */
public class ComedorUniversitario {
 
    static ArrayList<Estudiante> estudiantes = new ArrayList<>();
    static ArrayList<String> consumos = new ArrayList<>();
 
    static JTextField txtCodigo = new JTextField();
    static JTextField txtNombres = new JTextField();
    static JTextField txtCarrera = new JTextField();
    static DefaultListModel<String> modelo = new DefaultListModel<>();
    static JList<String> lista = new JList<>(modelo);
    static JComboBox<String> cboComida = new JComboBox<>(new String[] { "Desayuno", "Almuerzo", "Cena" });
    /**
     * Registra un nuevo estudiante en el sistema.
     * Verifica que los campos estén completos y que el código
     * del estudiante no se encuentre registrado anteriormente.
     */
    public static void registrarEstudiante() {
        String codigo = txtCodigo.getText().trim();
        String nombres = txtNombres.getText().trim();
        String carrera = txtCarrera.getText().trim();
 
        if (codigo.isEmpty() || nombres.isEmpty() || carrera.isEmpty()) {
            mensaje("Error: complete todos los campos.");
        } else if ((codigo + nombres + carrera).contains(";")) {
            mensaje("Error: no use el punto y coma (;).");
        } else if (busquedaLineal(codigo) != -1) {
            mensaje("Error: ya existe un estudiante con ese código.");
        } else {
            agregar(new Estudiante(codigo, nombres, carrera));
            txtCodigo.setText("");
            txtNombres.setText("");
            txtCarrera.setText("");
            mensaje("Estudiante registrado correctamente.");
        }
    }
    /**
     * Busca un estudiante mediante su código utilizando
     * el método de búsqueda lineal.
     *
     * @param codigo código del estudiante que se desea buscar
     * @return posición del estudiante o -1 si no existe
     */
    public static int busquedaLineal(String codigo) {
        for (int i = 0; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).codigo.equalsIgnoreCase(codigo)) {
                return i;
            }
        }
        return -1;
    }
    /**
     * Agrega un estudiante a la lista y actualiza
     * el modelo visual de la ventana.
     *
     * @param est objeto estudiante que se desea agregar
     */
    public static void agregar(Estudiante est) {
        estudiantes.add(est);
        modelo.addElement(est.codigo + " - " + est.nombres + " - " + est.carrera);
    }
    /**
     * Registra el consumo de comida del estudiante seleccionado,
     * almacenando la fecha, sus datos y el tipo de comida.
     */
    public static void registrarComida() {
        int i = lista.getSelectedIndex();
        if (i == -1) {
            mensaje("Error: seleccione un estudiante de la lista.");
            return;
        }
        Estudiante est = estudiantes.get(i);
        consumos.add(LocalDate.now() + ";" + est.codigo + ";" + est.nombres + ";" + cboComida.getSelectedItem());
        mensaje("Consumo registrado para " + est.nombres + ".");
    }
    /**
     * Elimina al estudiante seleccionado de la lista
     * después de solicitar confirmación.
     */
    public static void borrarEstudiante() {
        int i = lista.getSelectedIndex();
        if (i == -1) {
            mensaje("Error: seleccione un estudiante de la lista.");
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(null, "¿Borrar a " + estudiantes.get(i).nombres + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            estudiantes.remove(i); // se borra del ArrayList
            modelo.remove(i); // y de la lista de la ventana
            mensaje("Estudiante borrado. Pulse Guardar datos.");
        }
    }
    /**
     * Muestra el historial de consumos registrados
     * y la cantidad total de consumos realizados.
     */
    public static void consultarRegistros() {
        String texto = "Total de consumos: " + consumos.size() + "\n";
        for (int i = 0; i < consumos.size(); i++) {
            texto = texto + consumos.get(i).replace(";", "  |  ") + "\n";
        }
        mensaje(new JScrollPane(new JTextArea(texto, 12, 45)));
    }
    /**
     * Guarda la información de los estudiantes y sus consumos
     * en los archivos estudiantes.txt y consumos.txt.
     */
    public static void guardarDatos() {
        try (FileWriter fwEst = new FileWriter("estudiantes.txt");
                FileWriter fwCon = new FileWriter("consumos.txt")) {
            for (int i = 0; i < estudiantes.size(); i++) {
                Estudiante est = estudiantes.get(i);
                fwEst.write(est.codigo + ";" + est.nombres + ";" + est.carrera + "\n");
            }
            for (int i = 0; i < consumos.size(); i++) {
                fwCon.write(consumos.get(i) + "\n");
            }
            mensaje("Datos guardados correctamente.");
        } catch (IOException e) {
            mensaje("Error al guardar: " + e.getMessage());
        }
    }
    /**
     * Recupera la información de los estudiantes y consumos
     * almacenados previamente en archivos de texto.
     */
    public static void cargarDatos() {

        // Cargar estudiantes
        File archivoEstudiantes = new File("estudiantes.txt");

        if (archivoEstudiantes.exists()) {

            try (Scanner est = new Scanner(archivoEstudiantes)) {

                while (est.hasNextLine()) {

                    String[] d = est.nextLine().split(";", -1);

                    if (d.length == 3 && !d[0].isEmpty()) {
                        agregar(new Estudiante(d[0], d[1], d[2]));
                    }
                }

            } catch (IOException e) {
                mensaje("Error al leer estudiantes: " + e.getMessage());
            }
        }

        // Cargar consumos
        File archivoConsumos = new File("consumos.txt");

        if (archivoConsumos.exists()) {

            try (Scanner con = new Scanner(archivoConsumos)) {

                while (con.hasNextLine()) {
                    consumos.add(con.nextLine());
                }

            } catch (IOException e) {
                mensaje("Error al leer consumos: " + e.getMessage());
            }
        }
    }
    /**
     * Muestra mensajes o información mediante una ventana emergente.
     *
     * @param contenido texto o componente que se desea mostrar
     */
    public static void mensaje(Object contenido) {
        JOptionPane.showMessageDialog(null, contenido);
    }
    /**
     * Método principal del programa.
     * Crea la ventana gráfica, configura los botones
     * y carga los datos almacenados.
     *
     * @param args argumentos de ejecución del programa
     */
    public static void main(String[] args) {
        JFrame ventana = new JFrame("Sistema de Control de Comedor Universitario");
        ventana.setSize(780, 400);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 
        // Botones y lo que hace cada uno
        JButton btnRegistrar = new JButton("Registrar estudiante");
        btnRegistrar.addActionListener(e -> registrarEstudiante()); // al hacer clic
        JButton btnComida = new JButton("Registrar comida");
        btnComida.addActionListener(e -> registrarComida()); // al hacer clic
        JButton btnConsultar = new JButton("Consultar registros");
        btnConsultar.addActionListener(e -> consultarRegistros()); // al hacer clic
        JButton btnGuardar = new JButton("Guardar datos");
        btnGuardar.addActionListener(e -> guardarDatos()); // al hacer clic
 
        JButton btnBorrar = new JButton("Borrar estudiante");
        btnBorrar.addActionListener(e -> borrarEstudiante());
 
        // Formulario (arriba)
        JPanel formulario = new JPanel(new GridLayout(4, 2));
        formulario.add(new JLabel("Código del estudiante:"));
        formulario.add(txtCodigo);
        formulario.add(new JLabel("Nombres y apellidos:"));
        formulario.add(txtNombres);
        formulario.add(new JLabel("Carrera profesional:"));
        formulario.add(txtCarrera);
        formulario.add(new JLabel());
        formulario.add(btnRegistrar);
 
        // Comida y botones (abajo)
        JPanel abajo = new JPanel();
        abajo.add(cboComida);
        abajo.add(btnComida);
        abajo.add(btnConsultar);
        abajo.add(btnGuardar);
        abajo.add(btnBorrar);
 
        ventana.add(formulario, BorderLayout.NORTH);
        ventana.add(new JScrollPane(lista), BorderLayout.CENTER);
        ventana.add(abajo, BorderLayout.SOUTH);
        cargarDatos();
        ventana.setVisible(true);
    }
}