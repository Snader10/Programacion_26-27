package Tema_3.Cadenas.Ejercicios_Creados;

import java.util.Locale;

public class SepararReconstruir {

    static void main(String[] args) {

        String cadena = "JAVA ; PYTHON ; JAVASCRIPT";
        String resultado;

        String[] trozos = cadena.split(";");
        for (int i = 0; i < trozos.length; i++){
            trozos[i] = trozos[i].strip().toLowerCase(Locale.ROOT);
        }

        resultado = String.join(", ", trozos);
        IO.println(resultado);
    }
}
