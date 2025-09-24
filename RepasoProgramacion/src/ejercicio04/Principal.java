package ejercicio04;

public class Principal {
    public static void main(String[] args) {

        Producto p = new Producto(5,"Papas",123123);
        Producto a = new Alimentacion(10,"Manzana",32,1);
        Producto e =  new Electronica(1,"Teclado",333,false);

        System.out.println("Precio papas "+ p.calcularPVP(2,0,5,10,5));
        System.out.println("Precio Manzanas: "+ a.calcularPVP(1,10,10,10,2));
        System.out.println("Precio Electronica: "+ e.calcularPVP(1,0,10,10,3));
    }
}
