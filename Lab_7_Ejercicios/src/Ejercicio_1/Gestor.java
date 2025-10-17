/*************************************************************************************************
ARCHIVO		: Gestor.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Ejercicio_1;

import java.io.*;
import java.util.*;

public class Gestor {
	
	private ArrayList<Personaje> personajes;
    private final String ARCHIVO = "personajes.txt";

    public Gestor() {
        personajes = new ArrayList<>();
        cargar();
    }

    private void cargar() {
        File file = new File(ARCHIVO);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                Personaje p = Personaje.fromString(linea);
                if (p != null) personajes.add(p);
            }
        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }
    }

    private void guardar() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO))) {
            for (Personaje p : personajes) {
                pw.println(p.toString());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar archivo: " + e.getMessage());
        }
    }

    public void agregar(Personaje p) {
        for (Personaje per : personajes) {
            if (per.getNombre().equalsIgnoreCase(p.getNombre())) {
                System.out.println("El personaje ya existe.");
                return;
            }
        }
        personajes.add(p);
        guardar();
        System.out.println("Personaje agregado.");
    }

    public void mostrar() {
        if (personajes.isEmpty()) {
            System.out.println("No hay personajes registrados.");
        } else {
            for (Personaje p : personajes) {
                System.out.println(p);
            }
        }
    }

    public void eliminar(String nombre) {
        boolean eliminado = personajes.removeIf(p -> p.getNombre().equalsIgnoreCase(nombre));
        if (eliminado) {
            guardar();
            System.out.println("Personaje eliminado.");
        } else {
            System.out.println("No se encontró el personaje.");
        }
    }

    public void modificar(String nombre, int vida, int ataque, int defensa, int alcance) {
        for (Personaje p : personajes) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                p.setVida(vida);
                p.setAtaque(ataque);
                p.setDefensa(defensa);
                p.setAlcance(alcance);
                guardar();
                System.out.println("Personaje modificado.");
                return;
            }
        }
        System.out.println("No se encontró el personaje.");
    }
} 