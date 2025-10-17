/*************************************************************************************************
ARCHIVO		: Main.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Ejercicio_2;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        Gestor gestor = new Gestor();
        int opcion;

        do {
            System.out.println("\n--- MENÚ DE GESTIÓN ---");
            System.out.println("1. Agregar personaje");
            System.out.println("2. Mostrar personajes");
            System.out.println("3. Modificar personaje");
            System.out.println("4. Eliminar personaje");
            System.out.println("5. Salir");
            System.out.println("6. Modificar solo un atributo");
            System.out.println("7. Filtrar personajes por atributo");
            System.out.println("8. Mostrar estadísticas");
            System.out.println("9. Subir nivel a personaje");
            System.out.println("10. Importar personajes desde archivo");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Vida: ");
                    int vida = sc.nextInt();
                    System.out.print("Ataque: ");
                    int ataque = sc.nextInt();
                    System.out.print("Defensa: ");
                    int defensa = sc.nextInt();
                    System.out.print("Alcance: ");
                    int alcance = sc.nextInt();
                    gestor.agregar(new Personaje(nombre, vida, ataque, defensa, alcance));
                    break;

                case 2:
                    gestor.mostrar();
                    break;

                case 3:
                    System.out.print("Nombre del personaje a modificar: ");
                    String nombreMod = sc.nextLine();
                    System.out.print("Nueva vida: ");
                    vida = sc.nextInt();
                    System.out.print("Nuevo ataque: ");
                    ataque = sc.nextInt();
                    System.out.print("Nueva defensa: ");
                    defensa = sc.nextInt();
                    System.out.print("Nuevo alcance: ");
                    alcance = sc.nextInt();
                    gestor.modificar(nombreMod, vida, ataque, defensa, alcance);
                    break;

                case 4:
                    System.out.print("Nombre del personaje a eliminar: ");
                    String nombreElim = sc.nextLine();
                    gestor.eliminar(nombreElim);
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                    
                case 6:
                    System.out.print("Nombre del personaje: ");
                    String nombreAttr = sc.nextLine();
                    System.out.print("Atributo a modificar (vida, ataque, defensa, alcance): ");
                    String atributo = sc.nextLine();
                    System.out.print("Nuevo valor: ");
                    int valor = sc.nextInt();
                    sc.nextLine();
                    gestor.modificarAtributo(nombreAttr, atributo, valor);
                    break;

                case 7:
                    System.out.print("Atributo para filtrar (vida, ataque, defensa, alcance): ");
                    String filtrar = sc.nextLine();
                    gestor.filtrarPorAtributo(filtrar);
                    break;

                case 8:
                    gestor.mostrarEstadisticas();
                    break;

                case 9:
                    System.out.print("Nombre del personaje a subir de nivel: ");
                    String nombreNivel = sc.nextLine();
                    gestor.subirNivel(nombreNivel);
                    break;

                case 10:
                    System.out.print("Ruta del archivo a importar: ");
                    String ruta = sc.nextLine();
                    gestor.importarDesdeArchivo(ruta);
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 5);

        sc.close();
	}
}
