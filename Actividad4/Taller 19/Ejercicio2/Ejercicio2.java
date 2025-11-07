

public class Ejercicio2 {
    public static void main(String[] args) {
       
        Almacenamiento almacenamientoLocal = new AlmacenamientoLocal();
        Almacenamiento almacenamientoNube = new AlmacenamientoNube();

        GestorArchivos gestor1 = new GestorArchivos(almacenamientoLocal);
        GestorArchivos gestor2 = new GestorArchivos(almacenamientoNube);

        System.out.println("=== Sistema de Almacenamiento de Archivos ===");
        gestor1.guardarArchivo("documento.txt", "Contenido del archivo local");
        gestor1.recuperarArchivo("documento.txt");

        System.out.println("--------------------------------------------");

        gestor2.guardarArchivo("foto.png", "Datos de imagen en la nube");
        gestor2.recuperarArchivo("foto.png");
    }
}


interface Almacenamiento {
    void guardar(String nombreArchivo, String contenido);
    String recuperar(String nombreArchivo);
}


class AlmacenamientoLocal implements Almacenamiento {
    @Override
    public void guardar(String nombreArchivo, String contenido) {
        System.out.println(" Guardando '" + nombreArchivo + "' en el almacenamiento local...");
    }

    @Override
    public String recuperar(String nombreArchivo) {
        System.out.println(" Recuperando '" + nombreArchivo + "' desde el almacenamiento local...");
        return "Contenido del archivo local recuperado.";
    }
}


class AlmacenamientoNube implements Almacenamiento {
    @Override
    public void guardar(String nombreArchivo, String contenido) {
        System.out.println(" Subiendo '" + nombreArchivo + "' al almacenamiento en la nube...");
    }

    @Override
    public String recuperar(String nombreArchivo) {
        System.out.println(" Descargando '" + nombreArchivo + "' desde la nube...");
        return "Contenido del archivo en la nube recuperado.";
    }
}


class GestorArchivos {
    private final Almacenamiento almacenamiento;

    public GestorArchivos(Almacenamiento almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public void guardarArchivo(String nombre, String contenido) {
        almacenamiento.guardar(nombre, contenido);
    }

    public void recuperarArchivo(String nombre) {
        String contenido = almacenamiento.recuperar(nombre);
        System.out.println(" Archivo recuperado con éxito: " + contenido);
    }
}
