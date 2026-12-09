package Tema_3.Arrays;

import java.util.Arrays;

public class CopiaArrays {

    static void main(String[] args) {

        int[] numeros = {1, 2, 3, 4, 5};
        int[] otros = new int[numeros.length];

        //Copiar arrays a mano
        for (int i = 0; i < numeros.length; i++){
            otros[i] = numeros[i];
        }

        //Copiar arrays usando la clase Arrays.
        otros = Arrays.copyOf(numeros, numeros.length);



        //Pintar arrays a mano
        IO.print("[");
        for(int i=0; i < numeros.length; i++) {
            if (i == numeros.length-1) {
                IO.print(numeros[i]);
            } else {
                IO.print(numeros[i] + ", ");
            }
        }
        IO.println("]");

        //Pintar arrays con la clase de arrays
        IO.print(Arrays.toString(otros));
    }
}
