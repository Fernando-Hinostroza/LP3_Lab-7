/*************************************************************************************************
ARCHIVO		: Persona.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Actividad_5;

public class Persona {
    // Atributos protegidos
    protected String nombre;
    protected String telefono;
    protected String direccion;

    // Constructor
    public Persona(String nombre, String telefono, String direccion) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    // Getter para nombre
    public String getNombre() {
        return nombre;
    }

    // Método para mostrar los datos en formato de texto
    @Override
    public String toString() {
        return this.nombre + "\t" + this.telefono + "\t" + this.direccion + "\n";
    }
}