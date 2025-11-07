
public class Ejercicio3 {
    public static void main(String[] args) {
      
        Mensajero mensajero = new Mensajero();

        CanalMensaje email = new CanalEmail();
        CanalMensaje sms = new CanalSMS();
        CanalMensaje push = new CanalPush();

        System.out.println("Enviando mensajes por diferentes canales:\n");

        mensajero.enviarMensaje(email, "¡Hola! Este es un mensaje por correo electrónico.");
        mensajero.enviarMensaje(sms, "¡Hola! Este es un mensaje por SMS.");
        mensajero.enviarMensaje(push, "¡Hola! Este es un mensaje Push.");
    }
}


class Mensajero {
   
    public void enviarMensaje(CanalMensaje canal, String mensaje) {
        canal.enviar(mensaje);
    }
}


interface CanalMensaje {
    void enviar(String mensaje);
}


class CanalEmail implements CanalMensaje {
    @Override
    public void enviar(String mensaje) {
        System.out.println(" Enviando Email: " + mensaje);
    }
}


class CanalSMS implements CanalMensaje {
    @Override
    public void enviar(String mensaje) {
        System.out.println(" Enviando SMS: " + mensaje);
    }
}


class CanalPush implements CanalMensaje {
    @Override
    public void enviar(String mensaje) {
        System.out.println(" Enviando Notificación Push: " + mensaje);
    }
}

