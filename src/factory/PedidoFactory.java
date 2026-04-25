package factory;

public class PedidoFactory {
    
    public static Pedido crearPedido(String tipo, String id, double distancia, double peso, String paisDestino) {
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de pedido no puede ser null");
        }
        
        switch (tipo.toUpperCase()) {
            case "NACIONAL":
                System.out.println("🏭 Factory: Creando pedido nacional...");
                return new PedidoNacional(id, distancia, peso);
                
            case "INTERNACIONAL":
                System.out.println("🏭 Factory: Creando pedido internacional...");
                return new PedidoInternacional(id, distancia, peso, paisDestino);
                
            default:
                throw new IllegalArgumentException("Tipo de pedido desconocido: " + tipo);
        }
    }
}