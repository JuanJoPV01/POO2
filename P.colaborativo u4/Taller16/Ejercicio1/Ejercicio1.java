
public class Ejercicio1 {
    public static void main(String[] args) {
        Producto producto1 = new Producto("Camiseta", 50000);

        Descuento descuentoPorcentaje = new DescuentoPorcentaje(10); 
        Descuento descuentoFijo = new DescuentoFijo(8000);          

        System.out.println("Producto: " + producto1.getNombre());
        System.out.println("Precio original: $" + producto1.getPrecio());

        System.out.println("\nAplicando descuento por porcentaje (10%)...");
        System.out.println("Precio final: $" + descuentoPorcentaje.aplicarDescuento(producto1.getPrecio()));

        System.out.println("\nAplicando descuento fijo ($8,000)...");
        System.out.println("Precio final: $" + descuentoFijo.aplicarDescuento(producto1.getPrecio()));
    }
}


class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
}


abstract class Descuento {
    public abstract double aplicarDescuento(double precioOriginal);
}


class DescuentoPorcentaje extends Descuento {
    private double porcentaje;

    public DescuentoPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    @Override
    public double aplicarDescuento(double precioOriginal) {
        return precioOriginal - (precioOriginal * porcentaje / 100);
    }
}


class DescuentoFijo extends Descuento {
    private double monto;

    public DescuentoFijo(double monto) {
        this.monto = monto;
    }

    @Override
    public double aplicarDescuento(double precioOriginal) {
        double precioFinal = precioOriginal - monto;
        return (precioFinal < 0) ? 0 : precioFinal; 
    }
}
