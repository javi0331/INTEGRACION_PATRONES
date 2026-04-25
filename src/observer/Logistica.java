package observer;

import factory.Pedido;

public class Logistica implements Observer {
    private String area;
    
    public Logistica(String area) {
        this.area = area;
    }
    
    @Override
    public void update(Pedido pedido) {
        System.out.println("\n📦 [LOGÍSTICA - " + area + "]");
        System.out.println("   Pedido " + pedido.getId() + " → " + pedido.getEstado());
        System.out.println("   Acción requerida: Actualizar sistema de tracking");
    }
}