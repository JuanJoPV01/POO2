

interface Hablador {
    void hablar();
}


interface Trabajador {
    void trabajar();
}


class Persona implements Hablador, Trabajador {
    private String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    
    @Override
    public void hablar() {
        System.out.println(nombre + " está hablando.");
    }

  
    @Override
    public void trabajar() {
        System.out.println(nombre + " está trabajando.");
    }
}


public class Ejercicio1 {
    public static void main(String[] args) {
        Persona persona = new Persona("Juan");

        persona.hablar();  
    }
}
