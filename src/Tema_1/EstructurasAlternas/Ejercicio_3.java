package Tema_1.EstructurasAlternas;

public class Ejercicio_3 {

    static void main(String[] args) {

        double D = 0.0;

        int A = Integer.parseInt(IO.readln("Dime el primer número: "));
        int B = Integer.parseInt(IO.readln("Dime el segundo número: "));

        if (B != 0){
            D = A / B;
            IO.println("La división de los dos números es: " + D);
        } else {
            IO.println("El segundo número no puede ser cero");
        }
    }
}
