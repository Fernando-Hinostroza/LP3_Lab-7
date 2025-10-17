/*************************************************************************************************
ARCHIVO		: Persona.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Actividad_6;

public class Persona {
	protected String nif;
	protected String nombre;
	protected int edad;

	// Constructor
	public Persona(String nif, String nombre, int edad) {
		this.nif = nif;
		this.nombre = nombre;
		this.edad = edad;
	}

	public Persona() {
		this.nif = "";
		this.nombre = "";
		this.edad = 0;
	}

	// Getters
	public String getNombre() {
		return nombre;
	}

	public String getNif() {
		return nif;
	}

	public int getEdad() {
		return edad;
	}

	@Override
	public String toString() {
		return "NIF: " + nif + "\tNombre: " + nombre + "\tEdad: " + edad;
	}
}