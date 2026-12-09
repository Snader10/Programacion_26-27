package Tema_3.Arrays.Apuntes;

import java.util.Arrays;

public class Ejercicio_1 {

    //  Pide 10 números y muestra el mayor, el menor y la media.

    static void main(String[] args) {

        int[] numeros = new int[10];
        int maximo = Integer.MIN_VALUE, minimo = Integer.MAX_VALUE;
        double media = 0.0;

        //rellenamos
        for (int i = 0; i < numeros.length; i++){
            numeros[i] = Integer.parseInt(IO.readln("Dime un número: "));
        }

        //comparamos
        for (int i = 0; i < numeros.length; i++){

            //media
            media += numeros[i];

            //maximo
            if (numeros[i] > maximo){
                maximo = numeros[i];
            }

            //minimo
            if (numeros[i] < minimo){
                minimo = numeros[i];
            }
        }

        //solucion
        IO.println("El número mayor es: " + maximo);
        IO.println("El número menor es: " + minimo);
        IO.println("La media es: " + media / numeros.length);

    }

}
