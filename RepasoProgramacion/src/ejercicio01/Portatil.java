package ejercicio01;

public class Portatil extends Ordenador {

    private boolean seguroPantalla;
    private double costeSeguro;

    public Portatil(int capacidadDiscoDuro, int frecuenciaProcesador, double precioBase, String marca, boolean seguroPantalla, double costeSeguro) {
        super(capacidadDiscoDuro, frecuenciaProcesador, precioBase, marca);
        this.seguroPantalla = seguroPantalla;
        this.costeSeguro = costeSeguro;
    }

    public boolean isSeguroPantalla() {
        return seguroPantalla;
    }

    public void setSeguroPantalla(boolean seguroPantalla) {
        this.seguroPantalla = seguroPantalla;
    }

    public double getCosteSeguro() {
        return costeSeguro;
    }

    public void setCosteSeguro(double costeSeguro) {
        this.costeSeguro = costeSeguro;
    }

    @Override
    public String toString() {
        return "Portatil{" +
                "seguroPantalla=" + seguroPantalla +
                ", costeSeguro=" + costeSeguro +
                '}';
    }

    public double calcularPrecio(double ganancia){
        double precioFinal = super.calcularPrecio(ganancia);
        if(seguroPantalla){
            precioFinal+=costeSeguro;
        }

        return precioFinal;
    }
}
