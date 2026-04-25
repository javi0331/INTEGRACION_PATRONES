package decorator;

public class NotificacionBase implements Notificacion {
    
    @Override
    public void enviar(String mensaje) {
        System.out.println("📧 Enviando notificación: " + mensaje);
    }
}