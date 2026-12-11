package Activity6;

/**
 * Esta clase modela un contacto con un nombre y un número telefónico.
 * Aplica encapsulamiento mediante atributos privados y métodos get/set.
 *
 * @version 1.0/2026
 */
public class Contacto {

    private String nombre; // Atributo que define el nombre del contacto
    private long numero;   // Atributo que define el número telefónico del contacto

    /**
     * Constructor de la clase Contacto.
     *
     * @param nombre Parámetro que define el nombre del contacto.
     * @param numero Parámetro que define el número telefónico del contacto.
     */
    public Contacto(String nombre, long numero) {
        this.nombre = nombre;
        this.numero = numero;
    }

    /**
     * Método que devuelve el nombre del contacto.
     *
     * @return Nombre del contacto.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Método que establece el nombre del contacto.
     *
     * @param nombre Nuevo nombre del contacto.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Método que devuelve el número telefónico del contacto.
     *
     * @return Número telefónico del contacto.
     */
    public long getNumero() {
        return numero;
    }

    /**
     * Método que establece el número telefónico del contacto.
     *
     * @param numero Nuevo número telefónico del contacto.
     */
    public void setNumero(long numero) {
        this.numero = numero;
    }

    /**
     * Convierte el contacto al formato de almacenamiento en archivo de texto.
     *
     * @return Cadena con el formato "nombre!numero".
     */
    public String aFormatoArchivo() {
        return nombre + "!" + numero;
    }

    /**
     * Representación legible del contacto para mostrar en la interfaz.
     *
     * @return Cadena formateada con nombre y número.
     */
    @Override
    public String toString() {
        return "Nombre: " + nombre + "  |  Número: " + numero;
    }
}
