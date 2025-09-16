package t5.vehiculo;

public class Vehiculo {
    protected String tipo;
    
    public Vehiculo() {
        this.tipo = "Desconocido";
    }
    public Vehiculo(String tipo) {
        this.tipo = tipo;
    }
    public String getTipo() {
        return tipo;
    }
}
