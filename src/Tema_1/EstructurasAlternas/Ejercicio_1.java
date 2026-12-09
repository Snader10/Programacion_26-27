package Tema_1.EstructurasAlternas;

public class Ejercicio_1 {

    static void main(String[] args) {

        IO.println("Dime dos números");

        int pri = Integer.parseInt(IO.readln("Dime el primer número: "));
        int seg = Integer.parseInt(IO.readln("Dime el segundo número: "));

        if (pri > seg){
            IO.println("El primer número es mayor que el segundo número");
        } else {
            IO.println("El primero no es mayor que el segundo número");
        }
    }
}
