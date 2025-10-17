/*************************************************************************************************
ARCHIVO		: Fecha.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Actividad_6;

import java.io.Serializable;

public class Fecha implements Serializable {

    private static final long serialVersionUID = 1L;
    private int dia;
    private int mes;
    private int año;

    // Constructor con parámetros
    public Fecha(int dia, int mes, int año) {
        this.dia = dia;
        this.mes = mes;
        this.año = año;
    }

    // Constructor vacío
    public Fecha() {
    }

    // Getter y Setter para año
    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    // Getter y Setter para día
    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    // Getter y Setter para mes
    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    // Método para mostrar la fecha en formato legible
    @Override
    public String toString() {
        return dia + "/" + mes + "/" + año;
    }
}