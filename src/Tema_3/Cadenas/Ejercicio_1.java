package Tema_3.Cadenas;

public class Ejercicio_1 {

    //Busca todas las veces que aparece la subcadena "de" en el texto
    //indicando la posición donde aparece

    static void main(String[] args) {

        String cadena = "En un lugar de la mancha de cuyo nombre no quiero de acordarme";
        int contador = 0;
        int indice = 0;

        do {
            indice = cadena.indexOf("de", indice);

            if (indice != -1) {
                IO.println("La palabra 'de' aparece en la pocision: " + indice);
                indice += 2;
                contador++;
            }
        } while (indice != -1);

        IO.println("-----------------------------------------------------------------------------");
        IO.println("La palabra 'de' aparece en total: " + contador + " veces");
    }
}
