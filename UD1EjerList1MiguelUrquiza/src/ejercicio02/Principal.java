package ejercicio02;

import java.util.Random;

public class Principal {
    public static void main(String[] args) {
        //Escribe un programa que solicite las notas de una asignatura de 10 alumnos y calcule cuántos han
        //aprobado, cuántos suspendido y la nota media entre todos. Usar un array de doubles relleno de forma
        //aleatoria.
        double desde =0;
        double hasta=10;
        double media,suma=0;
        int tam  =10;
        int contadorSuspensos=0,aprobados;
        double [] notas = new double[tam];
        Random rnd= new Random(System.nanoTime());

        for(int i =0;i<notas.length;i++){
            notas[i] = rnd.nextDouble(hasta-desde)+desde;

            System.out.printf("%.2f\n",notas[i]);
            if(notas[i]<5){
                contadorSuspensos++;
            }
        }

        for (int i = 0;i< notas.length;i++){
            suma+=notas[i];
        }

        media = suma/ notas.length;

        System.out.println("Han aprobado: "+(tam-contadorSuspensos));
        System.out.println("Han suspendido: "+contadorSuspensos);
        System.out.printf("La media de la clase es: %.2f", media);

    }
}
