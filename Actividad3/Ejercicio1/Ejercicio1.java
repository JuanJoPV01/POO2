package Actividad3.Ejercicio1;

public class Ejercicio1 {
    public static void main(String[] args) {
       
        Figura figura1 = new Circulo(5);
        Figura figura2 = new Rectangulo(4, 6);
        Figura figura3 = new Figura();

        figura1.calcularArea(); 
        figura2.calcularArea(); 
        figura3.calcularArea(); 
    }
}
