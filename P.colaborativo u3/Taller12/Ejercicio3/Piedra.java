package Ejercicio3;

// Ejemplo de mala práctica
public class Piedra implements Volador {
    @Override
    public void volar() {
        System.out.println("La piedra no puede volar, esto no tiene sentido ");
    }
}
