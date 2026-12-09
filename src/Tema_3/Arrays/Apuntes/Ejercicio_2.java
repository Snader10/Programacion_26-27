package Tema_3.Arrays.Apuntes;

public class Ejercicio_2 {

    //Pide 10 números y muéstralos en orden inverso al introducido.

    static void main(String[] args) {

        int[] numeros = new int[10];

        //pedimos los 10 numeros
        for (int i  = 0; i < numeros.length; i++){
            numeros[i] = Integer.parseInt(IO.readln("Dime un número: "));
        }

        //invertimos
        for (int i = numeros.length - 1; i >= 0; i--){
            IO.print(numeros[i] + ", ");
        }
    }
}
