/*************************************************************************************************
ARCHIVO		: TestFile.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Actividad_1;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class TestFile {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        // Solicitar al usuario el nombre del archivo o directorio
        System.out.print("Escriba el nombre del archivo o directorio: ");
        Path ruta = Paths.get(sc.nextLine());

        // Verificar si existe el archivo o directorio
        if (Files.exists(ruta)) {
            System.out.printf("¡Sí existe! Nombre: %s%n", ruta.getFileName());
            System.out.printf("¿Es un directorio? %s%n", Files.isDirectory(ruta) ? "Sí" : "No");
            System.out.printf("¿Es una ruta absoluta? %s%n", ruta.isAbsolute() ? "Sí" : "No");
            System.out.printf("Fecha de última modificación: %s%n", Files.getLastModifiedTime(ruta));
            System.out.printf("Tamaño: %d bytes%n", Files.size(ruta));
            System.out.printf("Ruta absoluta: %s%n", ruta.toAbsolutePath());

            // Si es un directorio, mostrar su contenido
            if (Files.isDirectory(ruta)) {
                System.out.println("\nContenido del directorio:");
                try (DirectoryStream<Path> flujoDirectorio = Files.newDirectoryStream(ruta)) {
                    for (Path p : flujoDirectorio) {
                        System.out.println(p);
                    }
                }
            }
        } else {
            System.out.printf("¡No existe! Ruta: %s%n", ruta);
        }

        sc.close();
    }
}