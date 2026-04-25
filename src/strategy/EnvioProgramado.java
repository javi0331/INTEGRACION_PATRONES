package strategy;

public class EnvioProgramado implements EstrategiaEnvio {
    
    @Override
    public double calcularCosto(double distancia, double peso) {
        return 8000 + (distancia * 150) + (peso * 700);
    }
    
    @Override
    public String getTipo() {
        return "Envío Programado (fecha específica)";
    }
}