package ejercicio01;

public class Principal {
    public static void main(String[] args) {
        //Crear un programa con una clase Ordenador que permita modelar uno con características como
        //capacidad de disco duro, frecuencia del procesador, precio base y marca. Crear dos clases hijas,
        //llamadas Sobremesa y Portátil. Añadir a Sobremesa el atributo precioMontaje y al portátil otro atributo
        //que será un booleano por si se quiere o no seguro para la pantalla y otro con la cantidad a pagar por
        //dicho seguro.
        //La clase madre debe tener un método para calcular el precio de venta al público aplicando un % de
        //ganancia del vendedor al precio base. Este método se debe reescribir en las clases hijas sumando la
        //cantidad adecuada en el caso del montaje o la cantidad del seguro solo si el cliente lo quiere contratar.
        //Crear un main sencillo (no es necesario crear menú) para comprobar todo, basta llamar a los métodos
        //en orden adecuado y mostrar el resultado de los cálculos que hace cada uno, es decir, el precio de venta
        //al público de un objeto de cada subtipo (uno de sobremesa y un portátil).


        Ordenador ordenador =  new Ordenador(20,12,100,"HP");
        Ordenador sobremesa =  new Sobremesa(100,5,200,"Asus",50);
        Ordenador portatil = new Portatil(1,2,50,"Rogue",true,10);


        System.out.println("Ordenador: "+ordenador.calcularPrecio(10));
        System.out.println("Sobremesa: "+sobremesa.calcularPrecio(10));
        System.out.println("Portatil: "+portatil.calcularPrecio(10));


    }
}
