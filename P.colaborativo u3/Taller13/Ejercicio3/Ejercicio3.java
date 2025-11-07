package Taller13.Ejercicio3;

public class Ejercicio3 {
    public static void main(String[] args) {
       
        BaseAbstracta ejemplo = new BaseAbstracta() {
            @Override
            public void mostrarMensaje() {
                System.out.println("Implementando método abstracto desde clase anónima");
            }
        };

        ejemplo.mostrarMensaje();
        ejemplo.saludar();
    }
}
