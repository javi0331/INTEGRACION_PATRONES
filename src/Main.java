import singleton.ConfiguracionSistema;
import strategy.*;
import factory.*;
import observer.*;
import decorator.*;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║    SISTEMA DE ENTREGAS - INTEGRACIÓN DE 5 PATRONES        ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        
        // ==================== SINGLETON ====================
        System.out.println("═".repeat(60));
        System.out.println("1. SINGLETON - Configuración Global");
        System.out.println("═".repeat(60));
        
        ConfiguracionSistema config = ConfiguracionSistema.getInstance();
        config.mostrarConfiguracion();
        
        pause(1000);
        
        // ==================== FACTORY ====================
        System.out.println("\n\n" + "═".repeat(60));
        System.out.println("2. FACTORY - Creación de Pedidos");
        System.out.println("═".repeat(60));
        
        Pedido pedido1 = PedidoFactory.crearPedido("NACIONAL", "PED-001", 50.0, 2.5, null);
        System.out.println("✓ " + pedido1.getTipo() + " creado");
        
        pause(1000);
        
        // ==================== STRATEGY ====================
        System.out.println("\n\n" + "═".repeat(60));
        System.out.println("3. STRATEGY - Cálculo de Costo de Envío");
        System.out.println("═".repeat(60));
        
        System.out.println("\n--- Estrategia 1: Envío Estándar ---");
        pedido1.setEstrategiaEnvio(new EnvioEstandar());
        System.out.println("Tipo: " + pedido1.getEstrategiaEnvio().getTipo());
        System.out.println("Costo: $" + String.format("%.2f", pedido1.calcularCostoTotal()));
        
        pause(1000);
        
        System.out.println("\n--- Estrategia 2: Envío Express ---");
        pedido1.setEstrategiaEnvio(new EnvioExpress());
        System.out.println("Tipo: " + pedido1.getEstrategiaEnvio().getTipo());
        System.out.println("Costo: $" + String.format("%.2f", pedido1.calcularCostoTotal()));
        
        pause(1000);
        
        // ==================== OBSERVER ====================
        System.out.println("\n\n" + "═".repeat(60));
        System.out.println("4. OBSERVER - Notificación de Cambios de Estado");
        System.out.println("═".repeat(60));
        
        Cliente cliente = new Cliente("Juan Pérez");
        Logistica logistica = new Logistica("Bodega Central");
        
        pedido1.attach(cliente);
        pedido1.attach(logistica);
        
        System.out.println("\n▶ Cambio de estado: CREADO → EN PREPARACIÓN");
        pedido1.cambiarEstado("EN PREPARACIÓN");
        
        pause(1500);
        
        System.out.println("\n▶ Cambio de estado: EN PREPARACIÓN → ENVIADO");
        pedido1.cambiarEstado("ENVIADO");
        
        pause(1500);
        
        System.out.println("\n▶ Cambio de estado: ENVIADO → ENTREGADO");
        pedido1.cambiarEstado("ENTREGADO");
        
        pause(1000);
        
        // ==================== DECORATOR ====================
        System.out.println("\n\n" + "═".repeat(60));
        System.out.println("5. DECORATOR - Extensión de Notificaciones");
        System.out.println("═".repeat(60));
        
        System.out.println("\n--- Notificación Simple ---");
        Notificacion notificacionSimple = new NotificacionBase();
        notificacionSimple.enviar("Tu pedido ha sido entregado");
        
        pause(1000);
        
        System.out.println("\n--- Notificación con Logging ---");
        Notificacion conLogging = new LoggingDecorator(new NotificacionBase());
        conLogging.enviar("Tu pedido ha sido entregado");
        
        pause(1000);
        
        System.out.println("\n--- Notificación con Cifrado + Logging + Reintentos ---");
        Notificacion notificacionCompleta = new RetryDecorator(
            new LoggingDecorator(
                new EncryptionDecorator(
                    new NotificacionBase()
                )
            ), 3
        );
        notificacionCompleta.enviar("Información sensible del pedido");
        
        // ==================== RESUMEN ====================
        System.out.println("\n\n" + "═".repeat(60));
        System.out.println("RESUMEN DE PATRONES APLICADOS");
        System.out.println("═".repeat(60));
        System.out.println("✓ SINGLETON: Configuración global única");
        System.out.println("✓ STRATEGY: Cambio dinámico de estrategia de envío");
        System.out.println("✓ FACTORY: Creación centralizada de pedidos");
        System.out.println("✓ OBSERVER: Notificación automática de cambios de estado");
        System.out.println("✓ DECORATOR: Extensión dinámica de notificaciones");
        System.out.println("═".repeat(60));
    }
    
    private static void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}