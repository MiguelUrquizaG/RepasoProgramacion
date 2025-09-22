package ejercicio01;

public class Sobremesa  extends Ordenador{

    private double precioMontaje;

    public Sobremesa(int capacidadDiscoDuro, int frecuenciaProcesador, double precioBase, String marca, double precioMontaje) {
        super(capacidadDiscoDuro, frecuenciaProcesador, precioBase, marca);
        this.precioMontaje = precioMontaje;
    }

    public double getPrecioMontaje() {
        return precioMontaje;
    }

    public void setPrecioMontaje(double precioMontaje) {
        this.precioMontaje = precioMontaje;
    }

    @Override
    public String toString() {
        return "Sobremesa{" +
                "precioMontaje=" + precioMontaje +
                '}';
    }

    @Override
    public double calcularPrecio(double ganancia) {
        return super.calcularPrecio(ganancia)+precioMontaje;
    }
}
