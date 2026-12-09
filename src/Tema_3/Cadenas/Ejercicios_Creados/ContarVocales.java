package Tema_3.Cadenas.Ejercicios_Creados;

public class ContarVocales {

    static void main(String[] args) {

        String cadena = "murcielago";
        int contador = 0;

        for (int i = 0; i < cadena.length(); i++){

            switch (cadena.charAt(i)){
                case 'a' -> contador++;
                case 'e' -> contador++;
                case 'i' -> contador++;
                case 'o' -> contador++;
                case 'u' -> contador++;
                default -> {}
            }
        }

        IO.println("En el texto hay " + contador + " vocales");
    }
}
