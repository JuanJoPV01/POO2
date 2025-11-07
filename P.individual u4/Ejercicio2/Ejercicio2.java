
public class Ejercicio2 {
    public static void main(String[] args) {
        Producto producto = new Producto("Audífonos Inalámbricos", 120000, 0.19);

        CalculadoraPrecio calculadora = new CalculadoraPrecio();
        GeneradorEtiqueta etiqueta = new GeneradorEtiqueta();

        double precioFinal = calculadora.calcularPrecioFinal(producto);
        producto.mostrarInformacion();

        System.out.println();
        etiqueta.generarEtiqueta(producto, precioFinal);
    }
}


class Producto {
    private String nombre;
    private double precioBase;
    private double impuesto;

    public Producto(String nombre, double precioBase, double impuesto) {
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.impuesto = impuesto;
    }

    public String getNombre() { return nombre; }
    public double getPrecioBase() { return precioBase; }
    public double getImpuesto() { return impuesto; }

    public void mostrarInformacion() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio base: $" + precioBase);
        System.out.println("Impuesto: " + (impuesto * 100) + "%");
    }
}


class CalculadoraPrecio {
    public double calcularPrecioFinal(Producto producto) {
        double precioFinal = producto.getPrecioBase() * (1 + producto.getImpuesto());
        System.out.println(" Precio final calculado: $" + precioFinal);
        return precioFinal;
    }
}


class GeneradorEtiqueta {
    public void generarEtiqueta(Producto producto, double precioFinal) {
        System.out.println("=== Etiqueta del Producto ===");
        System.out.println("Nombre: " + producto.getNombre());
        System.out.println("Precio final: $" + precioFinal);
        System.out.println("==============================");
    }
}
