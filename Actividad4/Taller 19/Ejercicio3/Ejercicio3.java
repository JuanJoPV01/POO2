

public class Ejercicio3 {
    public static void main(String[] args) {
      
        GeneradorReporte generadorPDF = new ReportePDF();
        GeneradorReporte generadorExcel = new ReporteExcel();

        GestorReportes gestor1 = new GestorReportes(generadorPDF);
        GestorReportes gestor2 = new GestorReportes(generadorExcel);

        System.out.println("=== Sistema de Reportes ===");
        gestor1.generar("Informe de Ventas");
        System.out.println("----------------------------");
        gestor2.generar("Resumen Financiero");
    }
}


interface GeneradorReporte {
    void generarReporte(String titulo);
}


class ReportePDF implements GeneradorReporte {
    @Override
    public void generarReporte(String titulo) {
        System.out.println(" Generando reporte PDF: " + titulo);
        System.out.println(" El reporte PDF ha sido generado correctamente.");
    }
}


class ReporteExcel implements GeneradorReporte {
    @Override
    public void generarReporte(String titulo) {
        System.out.println(" Generando reporte Excel: " + titulo);
        System.out.println(" El reporte Excel ha sido generado correctamente.");
    }
}


class GestorReportes {
    private final GeneradorReporte generador;

    public GestorReportes(GeneradorReporte generador) {
        this.generador = generador;
    }

    public void generar(String titulo) {
        generador.generarReporte(titulo);
    }
}
        