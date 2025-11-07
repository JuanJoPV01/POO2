
public class Ejercicio1 {
    public static void main(String[] args) {
        Reparador mecanico = new Mecanico();
        Limpiador personalLimpieza = new PersonalLimpieza();

        mecanico.reparar();
        personalLimpieza.limpiar();
    }
}


interface Reparador {
    void reparar();
}


interface Limpiador {
    void limpiar();
}


class Mecanico implements Reparador {
    @Override
    public void reparar() {
        System.out.println(" El mecánico está reparando el vehículo.");
    }
}

class PersonalLimpieza implements Limpiador {
    @Override
    public void limpiar() {
        System.out.println(" El personal de limpieza está limpiando las instalaciones.");
    }
}
