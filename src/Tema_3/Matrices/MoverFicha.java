package Tema_3.Matrices;

import java.util.Arrays;

public class MoverFicha {

    static void pintarTablero(int[][] tablero, int pos_i, int pos_j, int obj_i, int obj_j){
        for (int i = 0; i < tablero.length; i++){
            for (int j = 0; j < tablero[0].length; j++){
                if (i == pos_i && j == pos_j){
                    IO.print("1 ");
                } else if (i == obj_i && j == obj_j) {
                    IO.print("5 ");
                } else {
                    IO.print(tablero[i][j] + " ");
                }

            }
            IO.println(" ");
        }
    }

    static int generarAleatorio(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    static void main(String[] args) {

        //Declaramos las filas y columnas de la matriz
        final int NUM_FILAS = 11;
        final int NUM_COLUMNAS = 11;

        int[][] tablero = new int[NUM_FILAS][NUM_COLUMNAS];


        //Generamos la ubicacion donde aparece el jugador
        final int POS_I_INICIO = generarAleatorio(0, (NUM_FILAS - 1));
        final int POS_J_INICIO = generarAleatorio(0, (NUM_COLUMNAS - 1));


        //Generamos la ubicacion donde aparece el objeto
        final int obj_i = generarAleatorio(0, (NUM_FILAS - 1));
        final int obj_j = generarAleatorio(0, (NUM_COLUMNAS - 1));


        //Creamos una variable para utilizar la ubicacion del jugador sin afectar el numero aleatoriio
        int pos_i = POS_I_INICIO;
        int pos_j = POS_J_INICIO;


        //Pintamos la matriz
        pintarTablero(tablero, pos_i, pos_j, obj_i, obj_j);

        IO.println("");

        //Opciones de moverse
        int opcion = 0;
        do {
            if (pos_i == obj_i && pos_j == obj_j){
                IO.println("Has ganado el juego");
                break;
            }


            //Pintamos las opciones
            IO.println("Opciones de moverse: ");
            IO.println("1: Derecha");
            IO.println("2: Izquierda");
            IO.println("3: Abajo");
            IO.println("4: Arriba");
            IO.println("5: Salir");
            IO.println("");


            opcion = Integer.parseInt(IO.readln("Dime una opción: "));
            IO.println("");
            switch (opcion){
                case 1-> {
                    pos_j++;
                }
                case 2-> {
                    pos_j--;
                }
                case 3-> {
                    pos_i++;
                }
                case 4-> {
                    pos_i--;
                }
                case 5-> {
                    IO.println("Espero que te lo hayas pasado bien");
                }
                default -> {}
            }

            //Controlamos que el jugador no se salga del tablero
            try {
                tablero[pos_i][pos_j] = 0;
            } catch (ArrayIndexOutOfBoundsException ex) {
                IO.println("Te has salido del tablero, vuelve a comenzar");
                IO.println("");

                pos_i = POS_I_INICIO;
                pos_j = POS_J_INICIO;
            }

            IO.println("------------------------------------------------------");
            //Pintamos la table luego de las modificaciones
            pintarTablero(tablero, pos_i, pos_j, obj_i, obj_j);
            IO.println("");

        } while (opcion != 5);
    }
}
