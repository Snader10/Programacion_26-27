package Tema_1.EstructurasAlternas;

public class Ejercicio_5 {

    static void main(String[] args) {

        int anio = Integer.parseInt(IO.readln("Dime un año: "));

        if (anio % 4 == 0 && anio % 100 != 0 || anio % 400 == 0){
            IO.println("El año si es bisiesto");
        } else {
            IO.println("El año no es bisiesto");
        }
    }
}
