/*************************************************************************************************
ARCHIVO		: DemoJFileChooser.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Actividad_7;

import javax.swing.*;
import java.io.IOException;
import java.nio.file.*;

public class DemoJFileChooser extends JFrame {
    private final JTextArea areaSalida;

    public DemoJFileChooser() throws IOException {
        super("Demo de JFileChooser");
        areaSalida = new JTextArea(20, 40); // areaSalida cuenta con controles deslizables
        
        analizarRuta(); // Obtiene el objeto Path de archivo y muestra la información
    }

    public void analizarRuta() throws IOException {
        // ruta es un objeto Path con la ruta al archivo o directorio seleccionado por el usuario
        Path ruta = obtenerArchivoDirectorio();

        if (ruta != null && Files.exists(ruta)) {
            StringBuilder builder = new StringBuilder();
            builder.append(String.format("Nombre: %s%n", ruta.getFileName()));
            builder.append(String.format("Es directorio: %s%n", Files.isDirectory(ruta) ? "Sí" : "No"));
            builder.append(String.format("Es ruta absoluta: %s%n", ruta.isAbsolute() ? "Sí" : "No"));
            builder.append(String.format("Última modificación: %s%n", Files.getLastModifiedTime(ruta)));
            builder.append(String.format("Tamaño: %s%n", Files.size(ruta)));
            builder.append(String.format("Ruta: %s%n", ruta));
            builder.append(String.format("Ruta absoluta: %s%n", ruta.toAbsolutePath()));

            if (Files.isDirectory(ruta)) {
                builder.append(String.format("%nContenido del directorio:%n"));
                DirectoryStream<Path> flujo = Files.newDirectoryStream(ruta);
                for (Path p : flujo) {
                    builder.append(String.format("%s%n", p));
                }
            }

            areaSalida.setText(builder.toString()); // Muestra el contenido del objeto String
        } else {
            JOptionPane.showMessageDialog(this, ruta.getFileName() + " no existe.", "ERROR",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private Path obtenerArchivoDirectorio() {
        JFileChooser selectorArchivos = new JFileChooser();
        selectorArchivos.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);

        int resultado = selectorArchivos.showOpenDialog(this);

        if (resultado == JFileChooser.CANCEL_OPTION) {
            return null; // Si el usuario cancela el cuadro de diálogo, regresa null
        }

        // Devuelve objeto Path que representa el archivo seleccionado
        return selectorArchivos.getSelectedFile().toPath();
    }
}