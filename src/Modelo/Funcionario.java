package Modelo;

public class Funcionario {
    private static int contador = 1;
    private int id;
    private String nombre;

    public Funcionario(String nombre) {
        this.id = contador++;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return id + " - " + nombre;
    }
}
