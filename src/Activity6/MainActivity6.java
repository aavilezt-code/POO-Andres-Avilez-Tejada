package Activity6;

import javax.swing.SwingUtilities;

/**
 * Clase principal de la Actividad 6 que inicia la aplicación gráfica
 * de gestión de contactos (CRUD sobre archivo de texto).
 *
 * @version 1.0/2026
 */
public class MainActivity6 {

    /**
     * Método main que lanza la ventana principal en el hilo de eventos de Swing.
     *
     * @param args Argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal miVentanaPrincipal = new VentanaPrincipal();
            miVentanaPrincipal.setVisible(true);
        });
    }
}
