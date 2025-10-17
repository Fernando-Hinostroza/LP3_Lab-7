/*************************************************************************************************
ARCHIVO		: Main.java
FECHA		: 16/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package app;

import controlador.EmpleadoControlador;
import modelo.EmpleadoDAO;
import vista.EmpleadoVista;

public class Main {
	
    public static void main(String[] args) {
    	
        EmpleadoDAO dao = new EmpleadoDAO();
        EmpleadoVista vista = new EmpleadoVista();
        EmpleadoControlador controlador = new EmpleadoControlador(dao, vista);

        // Cargar empleados existentes
        System.out.println("📂 Cargando empleados desde archivo...");
        controlador.iniciar();
    }
}