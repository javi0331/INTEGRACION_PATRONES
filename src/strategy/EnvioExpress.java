package strategy;

public class EnvioExpress implements EstrategiaEnvio {
    
    @Override
    public double calcularCosto(double distancia, double peso) {
        return 15000 + (distancia * 200) + (peso * 1000);
    }
    
    @Override
    public String getTipo() {
        return "Envío Express (24 horas)";
    }
}