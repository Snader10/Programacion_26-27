package Tema_3.PruebaEscrita;

public class Encriptar_Desencriptar {

     /*
        Recibe un texto y lo convierte según estas transformaciones, aplicándose en este orden:
        Cambia todas las consonantes por su siguiente letra en el abecedario (z pasa a b).
        Las vocales a, e, i, o, u pasan a mayúsculas.
        Invierte el orden de las letras en cada palabra individual.
        Por ejemplo:
        Entrada:
        hola mundo
        Salida:
        Alpm Ovnpe
     */

    static String desencriptar(String cadena){
        StringBuilder sb = new StringBuilder(cadena);

        String[] trozos = sb.toString().split(" ");

        for (int i = 0; i < trozos.length; i++){
            trozos[i] = new StringBuilder(trozos[i]).reverse().toString();
        }

        sb = new StringBuilder(String.join(" ", trozos));

        for (int i = 0; i < sb.length(); i++){

            char letra = sb.charAt(i);

            switch (letra) {
                case 'A', 'E', 'I', 'O', 'U' -> {
                    sb.setCharAt(i, Character.toLowerCase(letra));
                }
                default -> {
                    if (letra >= 'b' && letra <= 'z' || (letra >= 'B' && letra <= 'Z')){
                        if (letra == 'b'){
                            letra = 'z';
                        } else if (letra == 'B'){
                            letra = 'Z';
                        } else{
                            letra--;
                        }
                        sb.setCharAt(i, letra);
                    }
                }
            }
        }

        return sb.toString();
    }



    static String encriptar(String cadena){
        StringBuilder sb = new StringBuilder(cadena);

        for (int i = 0; i < cadena.length(); i++){

            char letra = sb.charAt(i);

            switch (letra) {
                case 'a', 'e', 'i', 'o', 'u' -> {
                    sb.setCharAt(i, Character.toUpperCase(letra));
                }
                default -> {
                    if (letra >= 'b' && letra <= 'z'){
                        if (letra == 'z'){
                            letra = 'b';
                        } else {
                            letra = (char) (letra + 1);
                        }
                        sb.setCharAt(i, letra);
                    }
                }
            }
        }

        String[] trozos = sb.toString().split(" ");

        for (int i = 0; i < trozos.length; i++){
            trozos[i] = new StringBuilder(trozos[i]).reverse().toString();
        }

        String resultado = String.join(" ", trozos);

        return resultado;
    }

    static void main(String[] args) {

        String cadena = IO.readln("Dime el texto: ");

        String cifrado = encriptar(cadena);

        IO.println("Texto encriptado");
        IO.println(encriptar(cifrado));

        IO.println("");

        IO.println("Texto desencriptado");
        IO.println(desencriptar(cifrado));

    }
}
