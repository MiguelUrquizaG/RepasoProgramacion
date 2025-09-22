package ejercicio01;

public class Ordenador {
    private int capacidadDiscoDuro;
    private int frecuenciaProcesador;
    private double precioBase;
    private String marca;

    public Ordenador(int capacidadDiscoDuro, int frecuenciaProcesador, double precioBase, String marca) {
        this.capacidadDiscoDuro = capacidadDiscoDuro;
        this.frecuenciaProcesador = frecuenciaProcesador;
        this.precioBase = precioBase;
        this.marca = marca;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public int getCapacidadDiscoDuro() {
        return capacidadDiscoDuro;
    }

    public void setCapacidadDiscoDuro(int capacidadDiscoDuro) {
        this.capacidadDiscoDuro = capacidadDiscoDuro;
    }

    public int getFrecuenciaProcesador() {
        return frecuenciaProcesador;
    }

    public void setFrecuenciaProcesador(int frecuenciaProcesador) {
        this.frecuenciaProcesador = frecuenciaProcesador;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    @Override
    public String toString() {
        return super.toString();
    }

    public double calcularPrecio(double ganancia){

        double precioFinal;
        double denom =100;
        precioFinal = precioBase + (precioBase*ganancia/denom);

        return precioFinal;
    }
}
