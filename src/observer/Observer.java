package observer;

import factory.Pedido;

public interface Observer {
    void update(Pedido pedido);
}