package factory;

public class PedidoInternacional extends Pedido {
    private String paisDestino;
    
    public PedidoInternacional(String id, double distancia, double peso, String paisDestino) {
        super(id, distancia, peso);
        this.paisDestino = paisDestino;
    }
    
    @Override
    public double calcularCostoTotal() {
        double costoBase = super.calcularCostoTotal();
        return costoBase + 50000; // Tarifa internacional adicional
    }
    
    @Override
    public String getTipo() {
        return "PEDIDO INTERNACIONAL - Destino: " + paisDestino;
    }
}