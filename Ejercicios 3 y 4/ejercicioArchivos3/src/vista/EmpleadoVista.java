/*************************************************************************************************
ARCHIVO		: EmpleadoVista.java
FECHA		: 16/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package vista;

import java.util.Scanner;

public class EmpleadoVista {
	
    private Scanner scanner = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("\n===== MENÚ DE EMPLEADOS =====");
        System.out.println("1. Listar todos los empleados");
        System.out.println("2. Agregar un nuevo empleado");
        System.out.println("3. Buscar un empleado por número");
        System.out.println("4. Eliminar un empleado por número");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
        return scanner.nextInt();
    }

    public int leerNumero() {
        System.out.print("Ingrese el número del empleado: ");
        return scanner.nextInt();
    }

    public String leerNombre() {
        System.out.print("Ingrese el nombre del empleado: ");
        scanner.nextLine(); // limpiar buffer
        return scanner.nextLine();
    }

    public double leerSueldo() {
        System.out.print("Ingrese el sueldo del empleado: ");
        return scanner.nextDouble();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}