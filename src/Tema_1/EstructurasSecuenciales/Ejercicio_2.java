package Tema_1.EstructurasSecuenciales;

public class Ejercicio_2 {

    static void main(String[] args) {

        int base = Integer.parseInt(IO.readln("Dime la base del rectangulo: "));
        int altura = Integer.parseInt(IO.readln("Dime la altura del rectangulo: "));

        IO.println("El perimetro del rectangulo es: " + ((base * 2) + (altura * 2)));
        IO.println("El area del rectangulo es: " + (base * altura) + "m^2");
    }
}
