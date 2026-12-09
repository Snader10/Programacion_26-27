package Tema_3.Cadenas.Ejercicios_Creados;

public class ContarMayusculas {


    static void main(String[] args) {

        String cadena = "Hola MUNDO Java";
        int contador = 0;

        for (int i = 0; i < cadena.length(); i++){

            if (Character.isUpperCase(cadena.charAt(i))){
                contador++;
            }
        }

        IO.println("El texto tiene " + contador + " mayusculas");
    }

}
