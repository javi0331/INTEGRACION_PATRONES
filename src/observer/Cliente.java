package observer;

import factory.Pedido;

public class Cliente implements Observer {
    private String nombre;
    
    public Cliente(String nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public void update(Pedido pedido) {
        System.out.println("\n👤 [CLIENTE: " + nombre + "]");
        System.out.println("   Pedido " + pedido.getId() + " cambió a estado: " + pedido.getEstado());
    }
}