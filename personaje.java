

import java.util.Objects;

public abstract class personaje {
    private String nombre;
    private int nivel;
    private int salud;
    private String secreto;
    private final String llaveSecreta;

    public personaje(String nombre, int nivel, int salud, String secreto, String llaveSecreta) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.salud = salud;
        this.secreto = secreto;
        this.llaveSecreta = llaveSecreta;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public int getSalud() {
        return salud;
    }

    public void subirNivel() {
        this.nivel++;
    }

    public void recibirDanio(int danio) {
        if (danio > 0) {
            this.salud = Math.max(0, this.salud - danio);
        }
    }

    public void curar(int puntos) {
        if (puntos > 0) {
            this.salud += puntos;
        }
    }


    public abstract void actuar();

 
    public String revelarSecreto(String llave) {
        if (Objects.equals(llaveSecreta, llave)) {
            return secreto;
        } else {
            return " la  Llave es incorrecta. El secreto sigue no ha sido descubierto";
        }
    }

    public boolean cambiarSecreto(String llave, String nuevoSecreto) {
        if (Objects.equals(llaveSecreta, llave)) {
            this.secreto = nuevoSecreto;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("%s (Nivel: %d, Salud: %d)", nombre, nivel, salud);
    }
}
