package Tema_3.Cadenas.Ejercicios_Creados;

public class BuscarLetra {

    static void main(String[] args) {

        String cadena = "banana";
        int contador = 0;

        for (int i = 0; i < cadena.length(); i++){
            if (cadena.charAt(i) == 'a'){
                contador++;
            }
        }

        IO.println("La letra 'a' aparece " + contador + " veces");
    }
}
