/*************************************************************************************************
ARCHIVO		: Alumno.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Actividad_6;

public class Alumno extends Persona {
    private Fecha fechaMatricula;

    // Constructor con parámetros
    public Alumno(String nif, String nombre, int edad, Fecha fechaMatricula) {
        super(nif, nombre, edad);
        this.fechaMatricula = new Fecha();
        setFechaMatricula(fechaMatricula);
    }

    // Constructor vacío
    public Alumno() {
    }

    // Getter para fechaMatricula
    public Fecha getFechaMatricula() {
        return fechaMatricula;
    }

    // Setter para fechaMatricula (copia valores)
    public void setFechaMatricula(Fecha fechaMatricula) {
        this.fechaMatricula.setDia(fechaMatricula.getDia());
        this.fechaMatricula.setMes(fechaMatricula.getMes());
        this.fechaMatricula.setAño(fechaMatricula.getAño());
    }
}