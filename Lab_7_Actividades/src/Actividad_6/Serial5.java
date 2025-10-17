/*************************************************************************************************
ARCHIVO		: Serial5.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Actividad_6;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serial5 {
    public static void main(String[] args) {
        FileOutputStream fos = null;
        ObjectOutputStream salida = null;
        Alumno a;
        Fecha f;

        try {
            // Crear flujo de salida hacia el archivo
            fos = new FileOutputStream("ficheros/alumnos.dat");
            salida = new ObjectOutputStream(fos);

            // Primer alumno
            f = new Fecha(5, 9, 2011);
            a = new Alumno("12345678A", "Lucas González", 20, f);
            salida.writeObject(a);

            // Segundo alumno
            f = new Fecha(7, 9, 2011);
            a = new Alumno("98765432B", "Anacleto Jiménez", 19, f);
            salida.writeObject(a);

            // Tercer alumno
            f = new Fecha(8, 9, 2011);
            a = new Alumno("78234122R", "María Zapata", 21, f);
            salida.writeObject(a);

            System.out.println("Datos serializados correctamente en 'ficheros/alumnos.dat'.");

        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error de escritura: " + e.getMessage());
        } finally {
            try {
                if (fos != null) fos.close();
                if (salida != null) salida.close();
            } catch (IOException e) {
                System.out.println("Error al cerrar el archivo: " + e.getMessage());
            }
        }
    }
}