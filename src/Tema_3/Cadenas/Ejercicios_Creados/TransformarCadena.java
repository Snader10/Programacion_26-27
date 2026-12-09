package Tema_3.Cadenas.Ejercicios_Creados;

public class TransformarCadena {

    static void main(String[] args) {

        String cadena = "HoLa JaVa";
        StringBuilder sb = new StringBuilder(cadena);


        //Vocales
        for (int i = 0; i < cadena.length(); i++) {
            switch (sb.charAt(i)) {
                case 'a' -> sb.setCharAt(i, 'A');
                case 'e' -> sb.setCharAt(i, 'E');
                case 'i' -> sb.setCharAt(i, 'I');
                case 'o' -> sb.setCharAt(i, 'O');
                case 'u' -> sb.setCharAt(i, 'U');
                default -> {}
            }
        }


        //Consonantes
        for (int i = 0; i < cadena.length(); i++) {
            switch (sb.charAt(i)) {
                case 'L' -> sb.setCharAt(i, 'l');
                case 'H' -> sb.setCharAt(i, 'h');
                case 'J' -> sb.setCharAt(i, 'j');
                case 'V' -> sb.setCharAt(i, 'v');
                default -> {}
            }
        }

        sb.reverse();
        IO.println(sb);


    }

}
