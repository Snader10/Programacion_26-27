package Tema_3.Arrays.Apuntes;

import java.util.Arrays;

public class Ejercicio_3 {

    static void main(String[] args) {

        //Dado un array, crea otro con los elementos que estén en posición par
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
        int[] pares = new int[numeros.length];

        int j = 0;
        for (int i = 0; i < numeros.length; i++){
            if (i % 2 == 0){
                pares[i] = numeros[i];
                j++;
            }
        }

        IO.println(Arrays.toString(pares));
    }
}
