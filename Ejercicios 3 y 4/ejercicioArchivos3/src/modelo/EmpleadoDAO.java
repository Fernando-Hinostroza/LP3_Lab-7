/*************************************************************************************************
ARCHIVO		: EmpleadoDAO.java
FECHA		: 16/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package modelo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {
	
    private final String nombreArchivo = "empleados.txt";

    // Leer todos los empleados del archivo
    public List<Empleado> leerEmpleados() {
        List<Empleado> empleados = new ArrayList<>();

        File archivo = new File(nombreArchivo);
        if (!archivo.exists()) {
            return empleados; // Si no existe, devolvemos lista vacía
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length == 3) {
                    int numero = Integer.parseInt(partes[0]);
                    String nombre = partes[1];
                    double sueldo = Double.parseDouble(partes[2]);
                    empleados.add(new Empleado(numero, nombre, sueldo));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("❌ Error al leer el archivo: " + e.getMessage());
        }

        return empleados;
    }

    // Guardar lista completa de empleados en el archivo
    private void guardarEmpleados(List<Empleado> empleados) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo))) {
            for (Empleado emp : empleados) {
                bw.write(emp.getNumero() + "," + emp.getNombre() + "," + emp.getSueldo());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("❌ Error al guardar los empleados: " + e.getMessage());
        }
    }

    // Agregar un empleado nuevo
    public void agregarEmpleado(Empleado empleado) {
        List<Empleado> empleados = leerEmpleados();

        // Validar que no exista el número
        for (Empleado emp : empleados) {
            if (emp.getNumero() == empleado.getNumero()) {
                System.out.println("⚠️ Ya existe un empleado con ese número.");
                return;
            }
        }

        empleados.add(empleado);
        guardarEmpleados(empleados);
        System.out.println("✅ Empleado agregado correctamente.");
    }

    // Buscar un empleado por número
    public Empleado buscarEmpleado(int numero) {
        List<Empleado> empleados = leerEmpleados();
        for (Empleado emp : empleados) {
            if (emp.getNumero() == numero) {
                return emp;
            }
        }
        return null;
    }

    // Eliminar un empleado por número
    public void eliminarEmpleado(int numero) {
        List<Empleado> empleados = leerEmpleados();
        boolean eliminado = empleados.removeIf(emp -> emp.getNumero() == numero);

        if (eliminado) {
            guardarEmpleados(empleados);
            System.out.println("✅ Empleado eliminado correctamente.");
        } else {
            System.out.println("⚠️ No se encontró un empleado con ese número.");
        }
    }
}