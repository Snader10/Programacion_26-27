package Tema_3.Cadenas.Ejercicios_Creados;

public class BuscarPalabras {

    static void main(String[] args) {

        String cadena = "java es fácil, java es interesante y java es útil";
        int contador = 0;
        int indice = 0;

        do {
            indice = cadena.indexOf("java", indice);

            if (indice != -1) {
                indice += 4;
                contador++;
            }
        } while (indice != -1);

        IO.println("La palabra 'java' aparece " + contador + " veces");
    }
}
