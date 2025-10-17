/*************************************************************************************************
ARCHIVO		: EmpleadoControlador.java
FECHA		: 16/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package controlador;

import java.util.List;

import modelo.Empleado;
import modelo.EmpleadoDAO;
import vista.EmpleadoVista;

public class EmpleadoControlador {
	
    private EmpleadoDAO dao;
    private EmpleadoVista vista;

    public EmpleadoControlador(EmpleadoDAO dao, EmpleadoVista vista) {
        this.dao = dao;
        this.vista = vista;
    }

    public void iniciar() {
        boolean salir = false;

        while (!salir) {
            int opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1:
                    listarEmpleados();
                    break;
                case 2:
                    agregarEmpleado();
                    break;
                case 3:
                    buscarEmpleado();
                    break;
                case 4:
                    eliminarEmpleado();
                    break;
                case 5:
                    salir = true;
                    vista.mostrarMensaje("👋 Saliendo del programa...");
                    break;
                default:
                    vista.mostrarMensaje("❌ Opción no válida. Intente de nuevo.");
            }
        }
    }

    private void listarEmpleados() {
        List<Empleado> empleados = dao.leerEmpleados();
        if (empleados.isEmpty()) {
            vista.mostrarMensaje("No hay empleados registrados.");
        } else {
            System.out.println("\n--- Lista de Empleados ---");
            for (Empleado emp : empleados) {
                System.out.println(emp);
            }
        }
    }

    private void agregarEmpleado() {
        try {
            int numero = vista.leerNumero();
            String nombre = vista.leerNombre();
            double sueldo = vista.leerSueldo();

            Empleado empleado = new Empleado(numero, nombre, sueldo);
            dao.agregarEmpleado(empleado);
        } catch (Exception e) {
            vista.mostrarMensaje("❌ Error al ingresar datos: " + e.getMessage());
        }
    }

    private void buscarEmpleado() {
        int numero = vista.leerNumero();
        Empleado empleado = dao.buscarEmpleado(numero);
        if (empleado != null) {
            vista.mostrarMensaje("Empleado encontrado: " + empleado);
        } else {
            vista.mostrarMensaje("⚠️ No se encontró el empleado con número " + numero);
        }
    }

    private void eliminarEmpleado() {
        int numero = vista.leerNumero();
        dao.eliminarEmpleado(numero);
    }
}