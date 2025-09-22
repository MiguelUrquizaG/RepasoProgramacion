package ejemplopolimorfismo;

public class Principal {
    public static void main(String[] args) {

        OperacionesFigura op = new OperacionesFigura();

        Cuadrado c =  new Cuadrado("Circulo","rojo",2);
        Cuadrado c2 =  new Cuadrado("Cuadrado","verde",5);
        Figura f =  new Cuadrado("Circulo2","Naranja",10);

        Figura [] figuras ={c,c2,f};

       //c.imprimirCirculo();
        System.out.println(c.calcularArea());
        System.out.println(c2.calcularArea());
        System.out.println(c2.calcularPerimetro());


        if(f instanceof Circulo){
            ((Circulo) f).mostrarRadianes();
        }else{
            System.out.println("No soy un cuadrado");
        }


        System.out.println(op.calcularSumaTodasAreas(figuras));

    }
}
