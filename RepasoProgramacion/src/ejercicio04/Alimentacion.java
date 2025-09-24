package ejercicio04;

public class Alimentacion  extends  Producto{

    private int diasCaducidad;
    private double descuentoCaducidad;

    public Alimentacion(double precioUnitario, String nombre, int codigoIdentificacion, int diasCaducidad) {
        super(precioUnitario, nombre, codigoIdentificacion);
        this.diasCaducidad = diasCaducidad;
    }

    public int getDiasCaducidad() {
        return diasCaducidad;
    }

    public void setDiasCaducidad(int diasCaducidad) {
        this.diasCaducidad = diasCaducidad;
    }

    @Override
    public double calcularPVP(int cantidad, double iva, double descuento, double impuesto, int topeCaducidad) {

        double total=super.calcularPVP(cantidad, iva, descuento, impuesto, topeCaducidad);

        if(diasCaducidad <topeCaducidad){
            total = total -(total*descuento/100);
        }

        return total;
    }

    //Se podria crear un método que se encargue de aplicar el descuento aparte y en el calcular PVP meter este
}
