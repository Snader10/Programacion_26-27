package Tema_3.Arrays.Apuntes;

public class Ejercicio_4 {

    //Cuenta cuántas veces aparece un valor dado dentro de un array.

    static void main(String[] args) {

        int[] numeros = { 1, 2, 2, 4, 5, 2, 7, 7, 9, 1 };
        int busco = 2;
        int contador = 0;

        for (int i = 0; i < numeros.length; i++){
            if (numeros[i] == busco){
                contador++;
            }
        }

        IO.println("El número " + busco + " aparece " + contador + " veces");
    }
}
