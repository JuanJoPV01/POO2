
public class Ejercicio2 {
    public static void main(String[] args) {
        CuentaBancaria cuenta1 = new CuentaBancaria("Juan", 1000);
        CuentaBancaria cuenta2 = new CuentaAhorros("María", 2000, 0.05);

        
        realizarOperaciones(cuenta1);
        realizarOperaciones(cuenta2);
    }

    public static void realizarOperaciones(CuentaBancaria cuenta) {
        System.out.println("----- Operaciones con la cuenta de " + cuenta.getTitular() + " -----");
        cuenta.depositar(500);
        cuenta.retirar(200);
        System.out.println("Saldo actual: $" + cuenta.getSaldo());

    
        if (cuenta instanceof CuentaAhorros) {
            ((CuentaAhorros) cuenta).aplicarInteres();
            System.out.println("Saldo tras aplicar interés: $" + cuenta.getSaldo());
        }

        System.out.println();
    }
}


class CuentaBancaria {
    private String titular;
    protected double saldo;

    public CuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double cantidad) {
        saldo += cantidad;
        System.out.println("Se depositaron $" + cantidad);
    }

    public void retirar(double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Se retiraron $" + cantidad);
        } else {
            System.out.println("Fondos insuficientes para retirar $" + cantidad);
        }
    }
}


class CuentaAhorros extends CuentaBancaria {
    private double tasaInteres;

    public CuentaAhorros(String titular, double saldoInicial, double tasaInteres) {
        super(titular, saldoInicial);
        this.tasaInteres = tasaInteres;
    }

    public void aplicarInteres() {
        double interes = saldo * tasaInteres;
        saldo += interes;
        System.out.println("Interés aplicado: $" + interes);
    }
}
