package Activity6;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/**
 * Esta clase gestiona las operaciones CRUD (Create, Read, Update, Delete)
 * sobre el archivo de texto "friendsContact.txt" utilizando RandomAccessFile.
 *
 * @version 1.0/2026
 */
public class GestorContactos {

    private static final String NOMBRE_ARCHIVO = "friendsContact.txt";
    private static final String ARCHIVO_TEMPORAL = "temp.txt";

    /**
     * Garantiza que el archivo de contactos exista antes de operar sobre él.
     *
     * @return Objeto File correspondiente al archivo de contactos.
     * @throws IOException Si ocurre un error al crear el archivo.
     */
    private File obtenerArchivo() throws IOException {
        File archivo = new File(NOMBRE_ARCHIVO);
        if (!archivo.exists()) {
            archivo.createNewFile();
        }
        return archivo;
    }

    /**
     * Operación CREATE: agrega un nuevo contacto si no existe previamente
     * el mismo nombre o el mismo número en el archivo.
     *
     * @param nuevoContacto Objeto Contacto a guardar.
     * @return true si el contacto fue creado; false si ya existía.
     * @throws IOException Si ocurre un error de lectura/escritura.
     */
    public boolean crearContacto(Contacto nuevoContacto) throws IOException {
        File archivo = obtenerArchivo();
        boolean encontrado = false;

        try (RandomAccessFile raf = new RandomAccessFile(archivo, "rw")) {
            while (raf.getFilePointer() < raf.length()) {
                String linea = raf.readLine();
                if (linea == null || linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split("!");
                if (partes.length < 2) {
                    continue;
                }
                String nombre = partes[0];
                long numero = Long.parseLong(partes[1]);

                if (nombre.equalsIgnoreCase(nuevoContacto.getNombre())
                        || numero == nuevoContacto.getNumero()) {
                    encontrado = true;
                    break;
                }
            }

            if (!encontrado) {
                raf.seek(raf.length());
                raf.writeBytes(nuevoContacto.aFormatoArchivo());
                raf.writeBytes(System.lineSeparator());
                return true;
            }
        }
        return false;
    }

    /**
     * Operación READ (individual): busca un contacto por su nombre.
     *
     * @param nombreBuscado Nombre del contacto a consultar.
     * @return Objeto Contacto si se encuentra; null en caso contrario.
     * @throws IOException Si ocurre un error de lectura.
     */
    public Contacto leerContacto(String nombreBuscado) throws IOException {
        File archivo = obtenerArchivo();

        try (RandomAccessFile raf = new RandomAccessFile(archivo, "r")) {
            while (raf.getFilePointer() < raf.length()) {
                String linea = raf.readLine();
                if (linea == null || linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split("!");
                if (partes.length < 2) {
                    continue;
                }
                if (partes[0].equalsIgnoreCase(nombreBuscado)) {
                    return new Contacto(partes[0], Long.parseLong(partes[1]));
                }
            }
        }
        return null;
    }

    /**
     * Operación READ (todos): retorna la lista completa de contactos guardados.
     *
     * @return Lista de objetos Contacto almacenados en el archivo.
     * @throws IOException Si ocurre un error de lectura.
     */
    public List<Contacto> leerTodosLosContactos() throws IOException {
        File archivo = obtenerArchivo();
        List<Contacto> lista = new ArrayList<>();

        try (RandomAccessFile raf = new RandomAccessFile(archivo, "r")) {
            while (raf.getFilePointer() < raf.length()) {
                String linea = raf.readLine();
                if (linea == null || linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split("!");
                if (partes.length < 2) {
                    continue;
                }
                lista.add(new Contacto(partes[0], Long.parseLong(partes[1])));
            }
        }
        return lista;
    }

    /**
     * Operación UPDATE: actualiza el número telefónico de un contacto existente
     * utilizando un archivo temporal.
     *
     * @param contactoActualizado Contacto con el nombre existente y el nuevo número.
     * @return true si el contacto fue actualizado; false si no existe.
     * @throws IOException Si ocurre un error de lectura/escritura.
     */
    public boolean actualizarContacto(Contacto contactoActualizado) throws IOException {
        File archivo = obtenerArchivo();
        boolean encontrado = false;

        try (RandomAccessFile raf = new RandomAccessFile(archivo, "rw")) {
            while (raf.getFilePointer() < raf.length()) {
                String linea = raf.readLine();
                if (linea == null || linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split("!");
                if (partes.length >= 2 && partes[0].equalsIgnoreCase(contactoActualizado.getNombre())) {
                    encontrado = true;
                    break;
                }
            }

            if (!encontrado) {
                return false;
            }

            File archivoTemp = new File(ARCHIVO_TEMPORAL);
            try (RandomAccessFile tmpraf = new RandomAccessFile(archivoTemp, "rw")) {
                tmpraf.setLength(0);
                raf.seek(0);

                while (raf.getFilePointer() < raf.length()) {
                    String linea = raf.readLine();
                    if (linea == null || linea.trim().isEmpty()) {
                        continue;
                    }
                    int indice = linea.indexOf('!');
                    if (indice == -1) {
                        continue;
                    }
                    String nombre = linea.substring(0, indice);
                    if (nombre.equalsIgnoreCase(contactoActualizado.getNombre())) {
                        linea = contactoActualizado.aFormatoArchivo();
                    }
                    tmpraf.writeBytes(linea);
                    tmpraf.writeBytes(System.lineSeparator());
                }

                raf.seek(0);
                tmpraf.seek(0);
                while (tmpraf.getFilePointer() < tmpraf.length()) {
                    raf.writeBytes(tmpraf.readLine());
                    raf.writeBytes(System.lineSeparator());
                }
                raf.setLength(tmpraf.length());
            }

            archivoTemp.delete();
        }
        return true;
    }

    /**
     * Operación DELETE: elimina un contacto existente a partir de su nombre
     * utilizando un archivo temporal.
     *
     * @param nombreEliminar Nombre del contacto a eliminar.
     * @return true si el contacto fue eliminado; false si no se encontró.
     * @throws IOException Si ocurre un error de lectura/escritura.
     */
    public boolean eliminarContacto(String nombreEliminar) throws IOException {
        File archivo = obtenerArchivo();
        boolean encontrado = false;

        try (RandomAccessFile raf = new RandomAccessFile(archivo, "rw")) {
            while (raf.getFilePointer() < raf.length()) {
                String linea = raf.readLine();
                if (linea == null || linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split("!");
                if (partes.length >= 2 && partes[0].equalsIgnoreCase(nombreEliminar)) {
                    encontrado = true;
                    break;
                }
            }

            if (!encontrado) {
                return false;
            }

            File archivoTemp = new File(ARCHIVO_TEMPORAL);
            try (RandomAccessFile tmpraf = new RandomAccessFile(archivoTemp, "rw")) {
                tmpraf.setLength(0);
                raf.seek(0);

                while (raf.getFilePointer() < raf.length()) {
                    String linea = raf.readLine();
                    if (linea == null || linea.trim().isEmpty()) {
                        continue;
                    }
                    int indice = linea.indexOf('!');
                    if (indice == -1) {
                        continue;
                    }
                    String nombre = linea.substring(0, indice);
                    if (nombre.equalsIgnoreCase(nombreEliminar)) {
                        continue;
                    }
                    tmpraf.writeBytes(linea);
                    tmpraf.writeBytes(System.lineSeparator());
                }

                raf.seek(0);
                tmpraf.seek(0);
                while (tmpraf.getFilePointer() < tmpraf.length()) {
                    raf.writeBytes(tmpraf.readLine());
                    raf.writeBytes(System.lineSeparator());
                }
                raf.setLength(tmpraf.length());
            }

            archivoTemp.delete();
        }
        return true;
    }
}
