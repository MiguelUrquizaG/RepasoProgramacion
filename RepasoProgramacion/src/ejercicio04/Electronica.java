package ejercicio04;

public class Electronica extends  Producto{

    private boolean impuestoLujo;

    public Electronica(double precioUnitario, String nombre, int codigoIdentificacion, boolean impuestoLujo) {
        super(precioUnitario, nombre, codigoIdentificacion);
        this.impuestoLujo = impuestoLujo;
    }

    public boolean isImpuestoLujo() {
        return impuestoLujo;
    }

    public void setImpuestoLujo(boolean impuestoLujo) {
        this.impuestoLujo = impuestoLujo;
    }

    @Override
    public double calcularPVP(int cantidad, double iva, double descuento, double impuesto, int topeCaducidad) {

        double total= super.calcularPVP(cantidad, iva, descuento, impuesto, topeCaducidad);

        if(impuestoLujo){
            total +=impuesto;
        }

        return total;
    }
}
