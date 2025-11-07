
public class Ejercicio2 {
    public static void main(String[] args) {
        Transferencia cuenta = new CuentaBancaria();
        Retiro cajero = new CajeroAutomatico();
        PagoFactura app = new AplicacionMovil();

        System.out.println("=== Operaciones Bancarias ===");
        cuenta.transferir(500);
        cajero.retirar(200);
        app.pagarFactura("Electricidad", 150);
    }
}


interface Transferencia {
    void transferir(double monto);
}

interface Retiro {
    void retirar(double monto);
}

interface PagoFactura {
    void pagarFactura(String servicio, double monto);
}

class CuentaBancaria implements Transferencia {
    @Override
    public void transferir(double monto) {
        System.out.println("Transfiriendo $" + monto + " desde la cuenta bancaria.");
    }
}

class CajeroAutomatico implements Retiro {
    @Override
    public void retirar(double monto) {
        System.out.println(" Retirando $" + monto + " desde el cajero automático.");
    }
}

class AplicacionMovil implements PagoFactura {
    @Override
    public void pagarFactura(String servicio, double monto) {
        System.out.println(" Pagando factura de " + servicio + " por $" + monto + " desde la app móvil.");
    }
}
