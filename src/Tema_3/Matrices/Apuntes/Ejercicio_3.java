package Tema_3.Matrices.Apuntes;

import java.util.Arrays;

public class Ejercicio_3 {

    //Calcula la suma de cada fila y la de cada columna.

    static void main(String[] args) {

        int[][] matriz = {
                { 22, 33, 9, 44, 99 },
                { 41, 51, 78, 12, 7 },
                { 66, 1, 39, 10, 47 }
        };

        int[] sumaFila = new int[matriz.length];
        int sumaColumna = 0;

        //suma de filas
        for (int i = 0; i < matriz.length; i++){
           for (int j = 0; j < matriz[0].length; j++){
               sumaFila[i] += matriz[i][j];
           }
        }

        //pintar fila
        IO.println("Suma de filas:");
        for (int i = 0; i < sumaFila.length; i++){
           IO.println("- Fila " + (i + 1) + " es: " + sumaFila[i]);
        }

        IO.println("------------------------------------------------");

        //suma de columnas
        IO.println("Suma de columnas:");
        for (int j = 0; j < matriz[0].length; j++){
            for (int i = 0; i < matriz.length; i++){
                sumaColumna += matriz[i][j];
            }
            //pintar columna
            IO.println("- Columna " + (j + 1) + " es: " + sumaColumna);
            sumaColumna = 0;
        }
    }
}
