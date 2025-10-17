/*************************************************************************************************
ARCHIVO		: TestFilePrueba.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Actividad_4;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JTextArea;

public class TestFilePrueba {

    public static void main(String[] args) {
        FileInputStream file = null;
        byte[] b = new byte[1024];

        try {
            // Abrir el archivo
            file = new FileInputStream("src/archivos/TestFile.java");
            file.read(b);

            // Convertir contenido a String
            String s = new String(b);

            // Mostrar contenido en una ventana
            ViewFile view = new ViewFile(s);
            view.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            view.setSize(400, 150);
            view.setVisible(true);

        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error de lectura: " + e.getMessage());
        } finally {
            try {
                if (file != null) file.close();
            } catch (IOException e) {
                System.out.println("Error al cerrar el archivo: " + e.getMessage());
            }
        }
    }
}

// Clase para mostrar el contenido en una ventana
class ViewFile extends JFrame {
    private JTextArea areaTexto;

    public ViewFile(String s) {
        super("Mostrando el contenido de un archivo");
        areaTexto = new JTextArea(s, 5, 40);
        add(areaTexto);
    }
}