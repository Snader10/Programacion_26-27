package Tema_3.Cadenas.Ejercicios_Creados;

public class EliminarEspacios {

    static void main(String[] args) {

        String cadena = "Hola mundo Java";
        String resultado;

        String[] trozos = cadena.split(" ");
        for (int i = 0; i < trozos.length; i++){
            trozos[i] = trozos[i].strip();
        }

        resultado = String.join("", trozos);
        IO.println(resultado);


    }
}
