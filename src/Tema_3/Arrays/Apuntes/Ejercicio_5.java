package Tema_3.Arrays.Apuntes;

public class Ejercicio_5 {

    //Comprueba si un array es capicúa (se lee igual del derecho y del revés).

    static void main(String[] args) {

        //posicion       0  1  2  3  4  5  6  7  8  9  10 11
        int[] numeros = {0, 1, 2, 3, 4, 5, 5, 4, 3, 2, 1, 0};
        boolean esCapicua = true;

        for (int i = 0; i < numeros.length / 2; i++){
            IO.print(numeros[i]);

            if (numeros[i] != numeros[numeros.length - 1 -i]){
                esCapicua = false;
                break;
            }
        }

        IO.println("Es capicua? " + esCapicua);
    }
}
