package Tema_3.Matrices;

public class CarritoCompra {

    static void main(String[] args) {

        //Vamos a tener un carrito de la compra
        String[] productos = {
                "iPhone 18 Pro", "Nintendo Switch 2", "PS5", "Keycron 60%"
        };

        double[] precios = {
                1500.0, 489.0, 1000.0, 140.0
        };

        int[] cantidades = {
                1, 2, 2, 3
        };

        //Tienes que pintar por pantalla el carrito de la compra
        //Fila 1: iPhone 18 Pro - Cant: 1 - Precio: 1500.0€ - Subtotal: 1500.0€
        //Fila 2: Nintendo Switch2 - Cant: 2 - Precio: 489.0€ - Subtotal: 978.0€
        //...
        //TotaL:   3500.0€ - Total (IVA): 4235.0€

        double precioTotal = 0;

        for (int i = 0; i < cantidades.length; i++){

            IO.println("Fila " + (i + 1) + ": " + productos[i] + " - Cant: " + cantidades[i] + " - Precio: " + precios[i] + " - subtotal: " + (precios[i] * cantidades[i]) + "€");
            precioTotal += (precios[i] * cantidades[i]);
        }

        IO.println("-----------------------------------------------------------------------------------");
        IO.println("Total: " + precioTotal + " - Total (IVA): " + (precioTotal + (precioTotal * 0.21)) + "€");

    }
}
