package ejemplopolimorfismo;

public class Cuadrado extends Figura{
    public double lado;

    public Cuadrado(String nombre, String color, double lado) {
        super(nombre, color);
        this.lado = lado;
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularPerimetro() {
        return 4*lado;
    }

    @Override
    public double calcularArea() {
        return lado*lado;
    }
}
