
public class Ejercicio3 {

  
    interface Conducible {
        void conducir();
    }

    
    interface Transportable {
        void cargarMercancia();
    }

   
    static class Coche implements Conducible {
        @Override
        public void conducir() {
            System.out.println("El coche se está conduciendo por la carretera.");
        }
    }

   
    static class Camion implements Conducible, Transportable {
        @Override
        public void conducir() {
            System.out.println("El camión está en marcha.");
        }

        @Override
        public void cargarMercancia() {
            System.out.println("El camión está cargando mercancía.");
        }
    }

    
    static class Bicicleta implements Conducible {
        @Override
        public void conducir() {
            System.out.println("La bicicleta está siendo pedaleada.");
        }
    }

    
    public static void main(String[] args) {
        Coche coche = new Coche();
        Camion camion = new Camion();
        Bicicleta bici = new Bicicleta();

        coche.conducir();
        camion.conducir();
        camion.cargarMercancia();
        bici.conducir();
    }
}
