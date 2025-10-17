/*************************************************************************************************
ARCHIVO		: Personaje.java
FECHA		: 10/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package Ejercicio_2;

public class Personaje {
	
	private String nombre;
    private int vida;
    private int ataque;
    private int defensa;
    private int alcance;

    public Personaje(String nombre, int vida, int ataque, int defensa, int alcance) {
        if (vida <= 0 || ataque <= 0 || defensa <= 0 || alcance <= 0)
            throw new IllegalArgumentException("Los valores deben ser mayores que cero");

        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.alcance = alcance;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        if (vida > 0) this.vida = vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        if (ataque > 0) this.ataque = ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public void setDefensa(int defensa) {
        if (defensa > 0) this.defensa = defensa;
    }

    public int getAlcance() {
        return alcance;
    }

    public void setAlcance(int alcance) {
        if (alcance > 0) this.alcance = alcance;
    }

    public String toString() {
        return nombre + "," + vida + "," + ataque + "," + defensa + "," + alcance;
    }
    
    public void subirNivel() {
        this.vida += this.vida / 10;
        this.ataque += this.ataque / 10;
        this.defensa += this.defensa / 10;
        this.alcance += this.alcance / 10;
    }

    public static Personaje fromString(String linea) {
        String[] partes = linea.split(",");
        if (partes.length == 5) {
            return new Personaje(partes[0],
                    Integer.parseInt(partes[1]),
                    Integer.parseInt(partes[2]),
                    Integer.parseInt(partes[3]),
                    Integer.parseInt(partes[4]));
        }
        return null;
    }
}
