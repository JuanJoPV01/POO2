package Actividad3.Ejercicio3;


public class Perro extends Animal {

    
    public void ladrar() {
        System.out.println("El perro ladra: ¡Wooof Wooof!");
    }

    
    @Override
    public void hacerSonido() {
       
        System.out.println("El animal hace un sonido."); 
    }
}
