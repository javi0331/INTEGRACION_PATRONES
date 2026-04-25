package decorator;

import java.time.LocalDateTime;

public class LoggingDecorator extends NotificacionDecorator {
    
    public LoggingDecorator(Notificacion notificacion) {
        super(notificacion);
    }
    
    @Override
    public void enviar(String mensaje) {
        System.out.println("📝 [LOGGING] " + LocalDateTime.now() + " - Iniciando envío...");
        notificacion.enviar(mensaje);
        System.out.println("📝 [LOGGING] Notificación registrada en log");
    }
}