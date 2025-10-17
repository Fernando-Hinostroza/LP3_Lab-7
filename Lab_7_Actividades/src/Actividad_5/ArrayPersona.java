/*************************************************************************************************
ARCHIVO		: ArrayPersona.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Actividad_5;

public class ArrayPersona {
    public Persona[] arreglo;
    final int max = 128;
    int tamano = 0;

    // Constructor
    public ArrayPersona() {
        this.arreglo = new Persona[this.max];
    }

    // Método para imprimir una persona por nombre
    public void printArray(String nombre) {
        for (int i = 0; i < this.tamano; i++) {
            if (this.arreglo[i].getNombre().equals(nombre)) {
                System.out.println(this.arreglo[i]);
            }
        }
    }

    // Método para agregar una persona al arreglo
    public void addArray(Persona persona) {
        if (this.tamano == max) {
            System.out.println("Error: El arreglo está lleno.");
            System.exit(1);
        }
        this.arreglo[this.tamano++] = persona;
    }
}