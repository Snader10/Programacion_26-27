package Tema_3.Cadenas.Ejercicios_Creados;

public class ComprobarPassword {

    static boolean sonValido(String pa){

        boolean valido = true;

        //password
        //caracteres
        if (pa.length() < 8){
            IO.println("La contraseña debe tener al menos 8 caracteres");
            valido = false;
        }

        //mayusculas
        int contadorM = 0;
        for (int i = 0; i < pa.length(); i++){
            if (Character.isUpperCase(pa.charAt(i))){
                contadorM++;
            }
        }
        if (contadorM < 1){
            IO.println("Debe haver al menos una mayuscula");
            valido = false;
        }

        //minuscula
        int contadorN = 0;
        for (int i = 0; i < pa.length(); i++){
            if (Character.isLowerCase(pa.charAt(i))){
                contadorN++;
            }
        }
        if (contadorN < 1){
            IO.println("El password debe tener al menos una minuscula");
            valido = false;
        }

        //numero
        int numero = 0;
        for (int i = 0; i < pa.length(); i++){
            if (Character.isDigit(pa.charAt(i))){
                numero++;
            }
        }
        if (numero < 1){
            IO.println("El password debe tener al menos un número");
            valido = false;
        }

        //simbolos
        if (!pa.contains("#") && !pa.contains("@") && !pa.contains("$")){
            IO.println("El password debe tener al menos un simbolo: #, @, $");
            valido = false;
        }

        return valido;
    }

    static void main(String[] args) {

        String password = "awdD124@";

        if (sonValido(password)){
            IO.println("Password aceptado");
        } else {
            IO.println("Password rechazado");
        }
    }
}
