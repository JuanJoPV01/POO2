package Ejercicio2;


public class Animal implements Volador, Nadador {
    private String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void volar() {
        System.out.println(nombre + " está volando por el cielo.");
    }

    @Override
    public void nadar() {
        System.out.println(nombre + " está nadando en el agua.");
    }
}
