package singleton;

public class ConfiguracionSistema {
    private static ConfiguracionSistema instance;
    
    private double impuesto;
    private String moneda;
    private double descuentoGlobal;
    
    private ConfiguracionSistema() {
        this.impuesto = 0.19; // 19% IVA
        this.moneda = "COP";
        this.descuentoGlobal = 0.0;
    }
    
    public static ConfiguracionSistema getInstance() {
        if (instance == null) {
            synchronized (ConfiguracionSistema.class) {
                if (instance == null) {
                    instance = new ConfiguracionSistema();
                }
            }
        }
        return instance;
    }
    
    public double getImpuesto() {
        return impuesto;
    }
    
    public void setImpuesto(double impuesto) {
        this.impuesto = impuesto;
    }
    
    public String getMoneda() {
        return moneda;
    }
    
    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }
    
    public double getDescuentoGlobal() {
        return descuentoGlobal;
    }
    
    public void setDescuentoGlobal(double descuentoGlobal) {
        this.descuentoGlobal = descuentoGlobal;
    }
    
    public void mostrarConfiguracion() {
        System.out.println("⚙️  CONFIGURACIÓN DEL SISTEMA");
        System.out.println("  Impuesto: " + (impuesto * 100) + "%");
        System.out.println("  Moneda: " + moneda);
        System.out.println("  Descuento global: " + (descuentoGlobal * 100) + "%");
    }
}