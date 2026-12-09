package Tema_3.Matrices.Apuntes;

public class Ejercicio_2 {

    //Suma dos matrices del mismo tamaño.

    //Pintar matriz
    static void pintar(int[][] m) {
        for(int i=0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                System.out.printf("%3d ", m[i][j]);
            }
            IO.println();
        }
    }

    static void main(String[] args) {

        int[][] m1 = {
                { 22, 33, 9, 44, 99 },
                { 41, 51, 78, 12, 7 },
                { 66, 1, 39, 10, 47 }
        };

        int[][] m2 = {
                { 11, 33, 9, 44, 99 },
                { 41, 61, 78, 12, 7 },
                { 66, 1, 49, 20, 77 }
        };

        int Filas = m1.length;
        int Columnas = m1[0].length;

        int[][] suma = new int[Filas][Columnas];

        for (int i = 0; i < Filas; i++){
            for (int j = 0; j < Columnas; j++){
                suma[i][j] = m1[i][j] + m2[i][j];
            }
        }

        pintar(suma);
    }
}
