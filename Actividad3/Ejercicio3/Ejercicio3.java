package Actividad3.Ejercicio3;

public class Ejercicio3 {
    public static void main(String[] args) {

        Animal animal = new Perro();

        animal.hacerSonido(); 
        
        
        Perro perro = (Perro) animal;
        perro.ladrar();

    }
}
