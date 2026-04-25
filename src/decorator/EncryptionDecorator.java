package decorator;

public class EncryptionDecorator extends NotificacionDecorator {
    
    public EncryptionDecorator(Notificacion notificacion) {
        super(notificacion);
    }
    
    @Override
    public void enviar(String mensaje) {
        String encriptado = encriptar(mensaje);
        System.out.println("🔒 [ENCRYPTION] Mensaje cifrado: " + encriptado);
        notificacion.enviar(encriptado);
    }
    
    private String encriptar(String mensaje) {
        return "***ENCRYPTED***[" + mensaje.length() + " chars]";
    }
}