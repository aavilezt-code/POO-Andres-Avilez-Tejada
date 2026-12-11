package Activity6;

import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Esta clase define la interfaz gráfica de usuario (GUI) mediante Swing
 * para realizar operaciones CRUD (Create, Read, Update, Delete) sobre
 * un archivo de texto de contactos.
 *
 * @version 1.0/2026
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

    private Container contenedor;
    private JLabel titulo, nombreLabel, numeroLabel, listaLabel;
    private JTextField campoNombre, campoNumero;
    private JButton botonCreate, botonRead, botonUpdate, botonDelete, botonLimpiar;
    private JTextArea areaContactos;
    private JScrollPane scrollContactos;
    private GestorContactos gestor;

    /**
     * Constructor de la clase VentanaPrincipal.
     */
    public VentanaPrincipal() {
        gestor = new GestorContactos();
        inicio();
        setTitle("Gestión de Contactos - CRUD Archivos de Texto");
        setSize(480, 440);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        cargarListaContactos();
    }

    /**
     * Método que crea, configura y posiciona los componentes gráficos.
     */
    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        titulo = new JLabel("Directorio de Contactos (friendsContact.txt)");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 15));
        titulo.setBounds(30, 15, 410, 25);

        nombreLabel = new JLabel("Nombre:");
        nombreLabel.setBounds(30, 55, 80, 25);
        campoNombre = new JTextField();
        campoNombre.setBounds(115, 55, 325, 25);

        numeroLabel = new JLabel("Número:");
        numeroLabel.setBounds(30, 95, 80, 25);
        campoNumero = new JTextField();
        campoNumero.setBounds(115, 95, 325, 25);

        botonCreate = new JButton("Create");
        botonCreate.setBounds(30, 140, 95, 30);
        botonCreate.addActionListener(this);

        botonRead = new JButton("Read");
        botonRead.setBounds(135, 140, 95, 30);
        botonRead.addActionListener(this);

        botonUpdate = new JButton("Update");
        botonUpdate.setBounds(240, 140, 95, 30);
        botonUpdate.addActionListener(this);

        botonDelete = new JButton("Delete");
        botonDelete.setBounds(345, 140, 95, 30);
        botonDelete.addActionListener(this);

        listaLabel = new JLabel("Contactos almacenados:");
        listaLabel.setBounds(30, 185, 220, 25);

        botonLimpiar = new JButton("Limpiar");
        botonLimpiar.setBounds(345, 182, 95, 25);
        botonLimpiar.addActionListener(this);

        areaContactos = new JTextArea();
        areaContactos.setEditable(false);
        areaContactos.setFont(new Font("Monospaced", Font.PLAIN, 12));
        scrollContactos = new JScrollPane(areaContactos);
        scrollContactos.setBounds(30, 215, 410, 170);

        contenedor.add(titulo);
        contenedor.add(nombreLabel);
        contenedor.add(campoNombre);
        contenedor.add(numeroLabel);
        contenedor.add(campoNumero);
        contenedor.add(botonCreate);
        contenedor.add(botonRead);
        contenedor.add(botonUpdate);
        contenedor.add(botonDelete);
        contenedor.add(listaLabel);
        contenedor.add(botonLimpiar);
        contenedor.add(scrollContactos);
    }

    /**
     * Gestiona los eventos generados por los botones del formulario.
     *
     * @param evento Evento de acción disparado por el usuario.
     */
    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == botonCreate) {
            accionCrear();
        } else if (evento.getSource() == botonRead) {
            accionLeer();
        } else if (evento.getSource() == botonUpdate) {
            accionActualizar();
        } else if (evento.getSource() == botonDelete) {
            accionEliminar();
        } else if (evento.getSource() == botonLimpiar) {
            limpiarCampos();
        }
    }

    /**
     * Ejecuta la operación Create validando nombre y número.
     */
    private void accionCrear() {
        String nombre = campoNombre.getText().trim();
        String numeroTexto = campoNumero.getText().trim();

        if (nombre.isEmpty() || numeroTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Debe ingresar tanto el nombre como el número.",
                    "Campos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (nombre.contains("!")) {
            JOptionPane.showMessageDialog(this,
                    "El nombre no puede contener el carácter '!'.",
                    "Formato inválido", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            long numero = Long.parseLong(numeroTexto);
            Contacto nuevo = new Contacto(nombre, numero);
            boolean creado = gestor.crearContacto(nuevo);

            if (creado) {
                JOptionPane.showMessageDialog(this,
                        "Contacto agregado correctamente.",
                        "Create", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarListaContactos();
            } else {
                JOptionPane.showMessageDialog(this,
                        "El nombre o el número ya existen en el archivo.",
                        "Contacto duplicado", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "El número debe contener únicamente dígitos válidos.",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al escribir en el archivo: " + ex.getMessage(),
                    "Error de E/S", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Ejecuta la operación Read: si hay un nombre escrito busca ese contacto;
     * si el campo está vacío, recarga y muestra todos los contactos del archivo.
     */
    private void accionLeer() {
        String nombre = campoNombre.getText().trim();

        try {
            if (nombre.isEmpty()) {
                cargarListaContactos();
                List<Contacto> todos = gestor.leerTodosLosContactos();
                JOptionPane.showMessageDialog(this,
                        "Se cargaron " + todos.size() + " contacto(s) desde el archivo.",
                        "Read", JOptionPane.INFORMATION_MESSAGE);
            } else {
                Contacto encontrado = gestor.leerContacto(nombre);
                if (encontrado != null) {
                    campoNombre.setText(encontrado.getNombre());
                    campoNumero.setText(String.valueOf(encontrado.getNumero()));
                    JOptionPane.showMessageDialog(this,
                            "Contacto encontrado:\n" + encontrado.toString(),
                            "Read", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    campoNumero.setText("");
                    JOptionPane.showMessageDialog(this,
                            "No se encontró ningún contacto con el nombre: " + nombre,
                            "Read", JOptionPane.WARNING_MESSAGE);
                }
            }
        } catch (IOException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al leer el archivo: " + ex.getMessage(),
                    "Error de lectura", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Ejecuta la operación Update para modificar el número de un contacto existente.
     */
    private void accionActualizar() {
        String nombre = campoNombre.getText().trim();
        String numeroTexto = campoNumero.getText().trim();

        if (nombre.isEmpty() || numeroTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese el nombre del contacto a actualizar y su nuevo número.",
                    "Campos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            long nuevoNumero = Long.parseLong(numeroTexto);
            Contacto contacto = new Contacto(nombre, nuevoNumero);
            boolean actualizado = gestor.actualizarContacto(contacto);

            if (actualizado) {
                JOptionPane.showMessageDialog(this,
                        "Contacto actualizado correctamente.",
                        "Update", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarListaContactos();
            } else {
                JOptionPane.showMessageDialog(this,
                        "El contacto '" + nombre + "' no existe.",
                        "Update", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "El nuevo número debe ser un valor numérico válido.",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al actualizar el archivo: " + ex.getMessage(),
                    "Error de E/S", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Ejecuta la operación Delete para eliminar un contacto por su nombre.
     */
    private void accionEliminar() {
        String nombre = campoNombre.getText().trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese el nombre del contacto que desea eliminar.",
                    "Campo vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar el contacto '" + nombre + "'?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            boolean eliminado = gestor.eliminarContacto(nombre);

            if (eliminado) {
                JOptionPane.showMessageDialog(this,
                        "Contacto eliminado correctamente.",
                        "Delete", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarListaContactos();
            } else {
                JOptionPane.showMessageDialog(this,
                        "El contacto '" + nombre + "' no existe.",
                        "Delete", JOptionPane.WARNING_MESSAGE);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al eliminar del archivo: " + ex.getMessage(),
                    "Error de E/S", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Limpia los campos de texto del formulario.
     */
    private void limpiarCampos() {
        campoNombre.setText("");
        campoNumero.setText("");
        campoNombre.requestFocus();
    }

    /**
     * Actualiza el área de texto con el listado actual del archivo.
     */
    private void cargarListaContactos() {
        try {
            List<Contacto> contactos = gestor.leerTodosLosContactos();
            StringBuilder sb = new StringBuilder();
            if (contactos.isEmpty()) {
                sb.append("No hay contactos registrados en friendsContact.txt.");
            } else {
                for (Contacto c : contactos) {
                    sb.append(c.toString()).append("\n");
                }
            }
            areaContactos.setText(sb.toString());
        } catch (IOException | NumberFormatException ex) {
            areaContactos.setText("Error al cargar contactos: " + ex.getMessage());
        }
    }
}
