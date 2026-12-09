package Tema_1.EstructurasAlternas;

public class Ejercicio_2 {

    static void main(String[] args) {

        IO.println("Dime un número y yo te dire si es par o impar");
        int num = Integer.parseInt(IO.readln("Dime un número: "));

        if (num % 2 == 0){
            IO.println("El número es par");
        } else {
            IO.println("El número es impar");
        }
    }
}
