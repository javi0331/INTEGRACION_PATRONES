package factory;

public class PedidoNacional extends Pedido {
    
    public PedidoNacional(String id, double distancia, double peso) {
        super(id, distancia, peso);
    }
    
    @Override
    public String getTipo() {
        return "PEDIDO NACIONAL";
    }
}