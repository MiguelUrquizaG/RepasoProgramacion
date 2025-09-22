package ejemplopolimorfismo;

public class OperacionesFigura {

    public double calcularElAreDeUnaFigura(Figura f){
        return f.calcularArea();
    }

    public double calcularSumaTodasAreas(Figura[]lista){
        double suma=0;
        for(Figura f : lista){
            suma+=calcularElAreDeUnaFigura(f);

            if(f instanceof  Circulo){
                ((Circulo) f).mostrarRadianes();

            }
        }



        return suma;
    }
}
