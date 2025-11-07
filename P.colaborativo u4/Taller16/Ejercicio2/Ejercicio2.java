
public class Ejercicio2 {
    public static void main(String[] args) {
        Documento documento = new Documento("Informe mensual de ventas");

        Exportador exportadorPDF = new ExportadorPDF();
        Exportador exportadorWord = new ExportadorWord();
        Exportador exportadorExcel = new ExportadorExcel();

        System.out.println("Exportando documento en diferentes formatos:\n");

        documento.exportar(exportadorPDF);
        documento.exportar(exportadorWord);
        documento.exportar(exportadorExcel);
    }
}


class Documento {
    private String contenido;

    public Documento(String contenido) {
        this.contenido = contenido;
    }

    
    public void exportar(Exportador exportador) {
        exportador.exportar(contenido);
    }

    public String getContenido() {
        return contenido;
    }
}


interface Exportador {
    void exportar(String contenido);
}


class ExportadorPDF implements Exportador {
    @Override
    public void exportar(String contenido) {
        System.out.println(" Exportando a PDF: " + contenido);
    }
}


class ExportadorWord implements Exportador {
    @Override
    public void exportar(String contenido) {
        System.out.println(" Exportando a Word: " + contenido);
    }
}


class ExportadorExcel implements Exportador {
    @Override
    public void exportar(String contenido) {
        System.out.println(" Exportando a Excel: " + contenido);
    }
}
