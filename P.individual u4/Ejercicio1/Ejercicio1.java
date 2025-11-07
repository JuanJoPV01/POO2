


public class Ejercicio1 {
    public static void main(String[] args) {
        Libro libro = new Libro("Cien Años de Soledad", "Gabriel García Márquez", 45000);

        ReporteLibro reporte = new ReporteLibro();
        PersistenciaLibro persistencia = new PersistenciaLibro();

        libro.mostrarInformacion();
        System.out.println();
        reporte.generarReporte(libro);
        System.out.println();
        persistencia.guardarEnArchivo(libro);
    }
}

class Libro {
    private String titulo;
    private String autor;
    private double precio;

    public Libro(String titulo, String autor, double precio) {
        this.titulo = titulo;
        this.autor = autor;
        this.precio = precio;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public double getPrecio() { return precio; }

    public void mostrarInformacion() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Precio: $" + precio);
    }
}


class ReporteLibro {
    public void generarReporte(Libro libro) {
        System.out.println("=== Reporte del Libro ===");
        System.out.println("Título: " + libro.getTitulo());
        System.out.println("Autor: " + libro.getAutor());
        System.out.println("Precio: $" + libro.getPrecio());
        System.out.println("==========================");
    }
}


class PersistenciaLibro {
    public void guardarEnArchivo(Libro libro) {
        System.out.println("Guardando el libro '" + libro.getTitulo() + "' en el sistema...");
        System.out.println(" Libro guardado correctamente.");
    }
}
