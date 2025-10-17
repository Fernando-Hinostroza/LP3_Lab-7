/*************************************************************************************************
ARCHIVO		: Agenda.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Actividad_5;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class Agenda {
    private ArrayPersona lista;
    private FileInputStream agendaFile;
    private final int longLinea = 32;

    // Constructor
    public Agenda() {
        this.lista = cargaContactos();
    }

    // Método principal de bucle para buscar nombres
    public void bucle() {
        String nombre;
        System.out.println("Introduzca un nombre o <Enter>");
        try {
            while (!"".equals(nombre = leeEntrada(System.in))) {
                lista.printArray(nombre);
                System.out.println("Introduzca un nombre o <Enter>");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Método para leer una línea desde un InputStream
    private String leeEntrada(InputStream entrada) throws IOException {
        byte[] chars = new byte[longLinea];
        int contador = 0;

        while (contador < longLinea && (chars[contador++] = (byte) entrada.read()) != '\n') {
            // Leer hasta salto de línea
        }

        if (chars[contador - 1] == -1) return null;
        return new String(chars, 0, contador - 1);
    }

    // Método para cargar una persona desde el archivo
    private Persona cargaAgenda() throws IOException {
        String nombre = leeEntrada(agendaFile);
        if (nombre == null) return null;

        String telefono = leeEntrada(agendaFile);
        String direccion = leeEntrada(agendaFile);

        return new Persona(nombre, telefono, direccion);
    }

    // Método para cargar todos los contactos desde el archivo
    private ArrayPersona cargaContactos() {
        ArrayPersona directorio = new ArrayPersona();
        Persona nuevaPersona;

        try {
            agendaFile = new FileInputStream("src/agenda.txt");

            while (true) {
                nuevaPersona = cargaAgenda();
                if (nuevaPersona == null) return directorio;
                directorio.addArray(nuevaPersona);
            }

        } catch (FileNotFoundException e) {
            System.out.println("No hay archivo de agenda");
        } catch (Exception e) {
            System.out.println("Error en la carga de los contactos");
            System.exit(1);
        }

        return directorio;
    }
}