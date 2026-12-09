package Tema_1.EstructurasAlternas;

public class Ejercicio_4 {

    static void main(String[] args) {

        double R = 0.0;

        double B = Double.parseDouble(IO.readln("Dime la base: "));
        double E = Double.parseDouble(IO.readln("Dime el exponente: "));

        if (E > 0){
            R = Math.pow(B, E);
        } else {
            R = Math.pow(B, E);
        }

        if (E == 0) {
            R = Math.pow(B, E);
        }

        IO.println("La división de los dos números es: " + R);
    }

}
