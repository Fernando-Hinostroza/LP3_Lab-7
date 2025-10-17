/*************************************************************************************************
ARCHIVO		: Binarios2.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Actividad_3;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Binarios2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FileOutputStream fos = null;
        DataOutputStream salida = null;

        double[][] matriz;
        int filas, columnas;

        // Solicitar número de filas
        do {
            System.out.print("Número de filas: ");
            filas = sc.nextInt();
        } while (filas <= 0);

        // Solicitar número de columnas
        do {
            System.out.print("Número de columnas: ");
            columnas = sc.nextInt();
        } while (columnas <= 0);

        // Crear la matriz
        matriz = new double[filas][columnas];

        // Lectura de datos por teclado
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("matriz[" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextDouble();
            }
        }

        // Crear el fichero de salida y escribir datos
        try {
            fos = new FileOutputStream("ficheros/matriz.dat");
            salida = new DataOutputStream(fos);

            // Escribir número de filas y columnas
            salida.writeInt(filas);
            salida.writeInt(columnas);

            // Escribir la matriz en el fichero
            for (int i = 0; i < filas; i++) {
                for (int j = 0; j < columnas; j++) {
                    salida.writeDouble(matriz[i][j]);
                }
            }

            System.out.println("Matriz guardada correctamente en 'ficheros/matriz.dat'.");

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
            sc.close();
        }
    }
}