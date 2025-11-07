
abstract class Empleado {
    protected String nombre;
    protected int id;

    public Empleado(String nombre, int id) {
        this.nombre = nombre;
        this.id = id;
    }

    public abstract double calcularSalario();

    public void mostrarDetalles() {
        System.out.println("Empleado: " + nombre);
        System.out.println("ID: " + id);
        System.out.println("Salario: $" + calcularSalario());
        System.out.println("-----------------------------");
    }
}


class Gerente extends Empleado {
    private double salarioBase;
    private double bono;

    public Gerente(String nombre, int id, double salarioBase, double bono) {
        super(nombre, id);
        this.salarioBase = salarioBase;
        this.bono = bono;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + bono;
    }
}


class Vendedor extends Empleado {
    private double salarioBase;
    private double comision;

    public Vendedor(String nombre, int id, double salarioBase, double comision) {
        super(nombre, id);
        this.salarioBase = salarioBase;
        this.comision = comision;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + comision;
    }
}


public class Ejercicio2 {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos Pérez", 101, 3000, 1000);
        Vendedor vendedor = new Vendedor("Ana Gómez", 102, 1500, 500);

        gerente.mostrarDetalles();
        vendedor.mostrarDetalles();
    }
}
