package Tema_3.Cadenas.Ejercicios_Creados;

public class InvertirPalabra {

    static void main(String[] args) {

        String cadena = "Hola Mundo Java";
        String resultado = "";

        String[] trozos  = cadena.split(" ");
        for (int i = 0; i < trozos.length; i++){
            trozos[i] = new StringBuilder(trozos[i]).reverse().toString();
        }

        resultado = String.join(" ", trozos);
        IO.println(resultado);






    }
}
