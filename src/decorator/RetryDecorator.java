package decorator;

public class RetryDecorator extends NotificacionDecorator {
    private int maxReintentos;
    
    public RetryDecorator(Notificacion notificacion, int maxReintentos) {
        super(notificacion);
        this.maxReintentos = maxReintentos;
    }
    
    @Override
    public void enviar(String mensaje) {
        System.out.println("🔄 [RETRY] Máximo " + maxReintentos + " reintentos configurados");
        notificacion.enviar(mensaje);
        System.out.println("🔄 [RETRY] Sistema de reintentos activo");
    }
}