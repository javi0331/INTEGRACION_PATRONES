package factory;

import java.util.ArrayList;
import java.util.List;
import observer.Observer;
import observer.Subject;
import singleton.ConfiguracionSistema;
import strategy.EstrategiaEnvio;

public abstract class Pedido implements Subject {
    protected String id;
    protected String estado;
    protected double distancia;
    protected double peso;
    protected EstrategiaEnvio estrategiaEnvio;
    protected List<Observer> observers;
    
    public Pedido(String id, double distancia, double peso) {
        this.id = id;
        this.distancia = distancia;
        this.peso = peso;
        this.estado = "CREADO";
        this.observers = new ArrayList<>();
    }
    
    public void setEstrategiaEnvio(EstrategiaEnvio estrategia) {
        this.estrategiaEnvio = estrategia;
    }
    
    public double calcularCostoTotal() {
        if (estrategiaEnvio == null) {
            throw new IllegalStateException("No se ha asignado estrategia de envío");
        }
        
        ConfiguracionSistema config = ConfiguracionSistema.getInstance();
        double costoBase = estrategiaEnvio.calcularCosto(distancia, peso);
        double conImpuesto = costoBase * (1 + config.getImpuesto());
        double conDescuento = conImpuesto * (1 - config.getDescuentoGlobal());
        
        return conDescuento;
    }
    
    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        notifyObservers();
    }
    
    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }
    
    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }
    
    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this);
        }
    }
    
    public String getId() {
        return id;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public abstract String getTipo();

    public EstrategiaEnvio getEstrategiaEnvio() {
    return estrategiaEnvio;
}
}