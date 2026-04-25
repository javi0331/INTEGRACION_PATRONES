package strategy;

public class EnvioEstandar implements EstrategiaEnvio {
    
    @Override
    public double calcularCosto(double distancia, double peso) {
        return 5000 + (distancia * 100) + (peso * 500);
    }
    
    @Override
    public String getTipo() {
        return "Envío Estándar (3-5 días)";
    }
}