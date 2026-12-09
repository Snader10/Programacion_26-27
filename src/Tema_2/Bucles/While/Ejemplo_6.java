package Tema_2.Bucles.While;

public class Ejemplo_6 {


    public static void main(String[] args) {
        //Ojo donde ponemos el decremento, delante o detrás

        int conta = 100;
        do {
            IO.print(conta-- + "\t");
        } while (conta >= 1);

        conta = 101;
        do {
            IO.print(--conta + "\t");
        } while (conta > 1);


    }
}
