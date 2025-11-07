

public class Ejercicio1 {
    public static void main(String[] args) {

        ServicioAutenticacion autenticacionLocal = new AutenticacionLocal();
        ServicioAutenticacion autenticacionOAuth = new AutenticacionOAuth();

        GestorAutenticacion gestor1 = new GestorAutenticacion(autenticacionLocal);
        GestorAutenticacion gestor2 = new GestorAutenticacion(autenticacionOAuth);

        System.out.println("=== Sistema de Autenticación ===");
        gestor1.iniciarSesion("juan", "1234");
        gestor2.iniciarSesion("juan@gmail.com", "token_oauth");
    }
}


interface ServicioAutenticacion {
    boolean autenticar(String usuario, String clave);
}


class AutenticacionLocal implements ServicioAutenticacion {
    @Override
    public boolean autenticar(String usuario, String clave) {
        System.out.println(" Autenticando localmente...");
        return "juan".equals(usuario) && "1234".equals(clave);
    }
}


class AutenticacionOAuth implements ServicioAutenticacion {
    @Override
    public boolean autenticar(String usuario, String clave) {
        System.out.println(" Autenticando con OAuth...");
        return usuario.contains("@") && clave.equals("token_oauth");
    }
}


class GestorAutenticacion {
    private final ServicioAutenticacion servicioAutenticacion;

    public GestorAutenticacion(ServicioAutenticacion servicioAutenticacion) {
        this.servicioAutenticacion = servicioAutenticacion;
    }

    public void iniciarSesion(String usuario, String clave) {
        if (servicioAutenticacion.autenticar(usuario, clave)) {
            System.out.println(" Autenticación exitosa para: " + usuario);
        } else {
            System.out.println(" Error de autenticación para: " + usuario);
        }
    }
}
