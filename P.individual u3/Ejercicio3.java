


abstract class Animal {
   
    public abstract void hacerSonido();

   
    public void comer() {
        System.out.println("El animal está comiendo...");
    }
}


class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("El perro dice: ¡Guau guau!");
    }

  
    @Override
    public void comer() {
        System.out.println("El perro está comiendo croquetas.");
    }
}

public class Ejercicio3 {
    public static void main(String[] args) {

        
        Perro p = new Perro();

       
        p.hacerSonido();

       
        p.comer();
    }
}
