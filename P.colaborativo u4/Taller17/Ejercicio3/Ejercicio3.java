
public class Ejercicio3 {
    public static void main(String[] args) {
        Transporte bici = new Bicicleta();
        Transporte coche = new Coche();

        probarTransporte(bici);
        probarTransporte(coche);
    }


    public static void probarTransporte(Transporte transporte) {
        System.out.println("Probando: " + transporte.getNombre());
        transporte.iniciar();
        transporte.detener();
        System.out.println();
    }
}


abstract class Transporte {
    private String nombre;

    public Transporte(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract void iniciar();
    public abstract void detener();
}


class Bicicleta extends Transporte {
    public Bicicleta() {
        super("Bicicleta");
    }

    @Override
    public void iniciar() {
        System.out.println("Pedaleando la bicicleta...");
    }

    @Override
    public void detener() {
        System.out.println("Frenando la bicicleta.");
    }
}


class Coche extends Transporte {
    public Coche() {
        super("Coche");
    }

    @Override
    public void iniciar() {
        System.out.println("Encendiendo el motor del coche...");
    }

    @Override
    public void detener() {
        System.out.println("Apagando el motor del coche.");
    }
}
