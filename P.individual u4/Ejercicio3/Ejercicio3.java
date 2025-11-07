
public class Ejercicio3 {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("juan123", "12345", "juan@example.com");

        ValidadorUsuario validador = new ValidadorUsuario();
        ServicioAutenticacion autenticador = new ServicioAutenticacion();

      
        if (validador.validarDatos(usuario)) {
      
            autenticador.autenticar(usuario, "12345");
        } else {
            System.out.println(" Datos del usuario inválidos. No se puede autenticar.");
        }
    }
}


class Usuario {
    private String nombreUsuario;
    private String contrasena;
    private String correo;

    public Usuario(String nombreUsuario, String contrasena, String correo) {
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
        this.correo = correo;
    }

    public String getNombreUsuario() { return nombreUsuario; }
    public String getContrasena() { return contrasena; }
    public String getCorreo() { return correo; }
}


class ValidadorUsuario {
    public boolean validarDatos(Usuario usuario) {
        boolean nombreValido = usuario.getNombreUsuario() != null && !usuario.getNombreUsuario().isEmpty();
        boolean correoValido = usuario.getCorreo().contains("@") && usuario.getCorreo().contains(".");
        boolean contrasenaValida = usuario.getContrasena().length() >= 4;

        if (nombreValido && correoValido && contrasenaValida) {
            System.out.println(" Datos del usuario válidos.");
            return true;
        } else {
            System.out.println(" Error: Datos del usuario incorrectos o incompletos.");
            return false;
        }
    }
}


class ServicioAutenticacion {
    public void autenticar(Usuario usuario, String contrasenaIngresada) {
        if (usuario.getContrasena().equals(contrasenaIngresada)) {
            System.out.println(" Usuario autenticado correctamente: " + usuario.getNombreUsuario());
        } else {
            System.out.println(" Contraseña incorrecta para el usuario " + usuario.getNombreUsuario());
        }
    }
}
