package strategy;

public interface EstrategiaEnvio {
    double calcularCosto(double distancia, double peso);
    String getTipo();
}