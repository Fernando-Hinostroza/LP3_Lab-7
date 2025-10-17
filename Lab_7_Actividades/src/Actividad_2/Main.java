/*************************************************************************************************
ARCHIVO		: Main.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Actividad_2;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitar texto al usuario
        System.out.println("Introduce texto. Para acabar introduce la cadena 'FIN':");

        try (PrintWriter salida = new PrintWriter("c:/ficheros/datos.txt")) { // Uso de try-with-resources
            String cadena = sc.nextLine();

            // Escribir en el archivo hasta que el usuario escriba "FIN"
            while (!cadena.equalsIgnoreCase("FIN")) {
                salida.println(cadena);
                cadena = sc.nextLine();
            }

            System.out.println("Datos guardados correctamente en el archivo.");
        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close(); // Cerrar el Scanner
        }
    }
}