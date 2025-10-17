/*************************************************************************************************
ARCHIVO		: Gestor.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Ejercicio_2;

import java.io.*;
import java.util.*; 

public class Gestor {
	
	private ArrayList<Personaje> personajes;
    private final String ARCHIVO = "personajes.txt";

    public Gestor() {
        personajes = new ArrayList<>();
        cargar();
        cargarAleatorios(); 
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

    public void modificarAtributo(String nombre, String atributo, int valor) {
        for (Personaje p : personajes) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                switch (atributo.toLowerCase()) {
                    case "vida": p.setVida(valor); break;
                    case "ataque": p.setAtaque(valor); break;
                    case "defensa": p.setDefensa(valor); break;
                    case "alcance": p.setAlcance(valor); break;
                    default:
                        System.out.println("Atributo inválido.");
                        return;
                }
                guardar();
                System.out.println("Atributo actualizado.");
                return;
            }
        }
        System.out.println("No se encontró el personaje.");
    }

    public void filtrarPorAtributo(String atributo) {
        personajes.sort((p1, p2) -> {
            switch (atributo.toLowerCase()) {
                case "vida": return p2.getVida() - p1.getVida();
                case "ataque": return p2.getAtaque() - p1.getAtaque();
                case "defensa": return p2.getDefensa() - p1.getDefensa();
                case "alcance": return p2.getAlcance() - p1.getAlcance();
                default: return 0;
            }
        });
        mostrar();
    }

    public void mostrarEstadisticas() {
        if (personajes.isEmpty()) {
            System.out.println("No hay personajes registrados.");
            return;
        }

        int total = personajes.size();
        double vidaProm = personajes.stream().mapToInt(Personaje::getVida).average().orElse(0);
        double ataqueProm = personajes.stream().mapToInt(Personaje::getAtaque).average().orElse(0);
        double defensaProm = personajes.stream().mapToInt(Personaje::getDefensa).average().orElse(0);
        double alcanceProm = personajes.stream().mapToInt(Personaje::getAlcance).average().orElse(0);

        System.out.println("Total de personajes: " + total);
        System.out.printf("Promedio Vida: %.2f\n", vidaProm);
        System.out.printf("Promedio Ataque: %.2f\n", ataqueProm);
        System.out.printf("Promedio Defensa: %.2f\n", defensaProm);
        System.out.printf("Promedio Alcance: %.2f\n", alcanceProm);
    }

    private void cargarAleatorios() {
        Personaje[] aleatorios = {
            new Personaje("Guerrero", 8, 6, 5, 3),
            new Personaje("Mago", 5, 9, 3, 7),
            new Personaje("Arquero", 6, 7, 4, 5)
        };
        for (Personaje p : aleatorios) {
            agregar(p);
        }
    }

    public void subirNivel(String nombre) {
        for (Personaje p : personajes) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                p.subirNivel();
                guardar();
                System.out.println("Nivel subido, atributos mejorados.");
                return;
            }
        }
        System.out.println("No se encontró el personaje.");
    }

    public void importarDesdeArchivo(String rutaArchivo) {
        File file = new File(rutaArchivo);
        if (!file.exists()) {
            System.out.println("Archivo no encontrado.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                Personaje p = Personaje.fromString(linea);
                if (p != null) personajes.add(p);
            }
            guardar();
            System.out.println("Personajes importados correctamente.");
        } catch (IOException e) {
            System.out.println("Error al importar: " + e.getMessage());
        }
    }
} 