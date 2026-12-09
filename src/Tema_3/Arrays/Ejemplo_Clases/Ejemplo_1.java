package Tema_3.Arrays.Ejemplo_Clases;

public class Ejemplo_1 {

    static void main(String[] args) {

        //Nos creamos una variable "notas" con 10 enteros
        int[] notas = new int[20];

        notas[0] = 7;
        notas[1] = 6;
        notas[2] = 9;
        notas[3] = 9;
        notas[4] = 1;
        notas[5] = 2;
        notas[6] = 5;
        notas[7] = 10;
        notas[8] = 4;
        notas[9] = 6;

        //IO.println("Nota " + notas[0]);

        //Recorrer el array - de 0 a 9 el índice del array
        for(int i=0; i < notas.length; i++) {
            IO.print(notas[i]);
        }

        IO.println("");
        IO.println("--------------");

        //Recorrer array del fin al principio - de 9 a 0 el índice del array
        for(int i=notas.length-1; i>=0; i--) {
            IO.print(notas[i]);
        }

    }
}
