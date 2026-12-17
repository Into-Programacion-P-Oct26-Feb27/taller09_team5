/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio06 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String[] productos = {"Café tradicional", "Café francés", "Café alemán"};
        double[] precios = {1.5, 2.1, 2.3};

        int[] tazasCompradas = new int[3];

        double totalPagar = 0.0;
        String cadenaAcumuladora = "El usuario ha comprado:\n\n";
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n--- MENÚ DE CAFÉS ---");
            for (int i = 0; i < productos.length; i++) {
                System.out.printf("%d. %s ($%.2f)\n", (i + 1), productos[i], precios[i]);
            }
            System.out.println("0. Finalizar compra");
            System.out.print("Seleccione el número del producto que desea comprar (1-3): ");
            int opcion = entrada.nextInt();

            if (opcion >= 1 && opcion <= 3) {
                int indice = opcion - 1;
                System.out.print("Ingrese el número de tazas de " + productos[indice] + ": ");
                int cantidad = entrada.nextInt();

                if (cantidad > 0) {
                    tazasCompradas[indice] += cantidad;
                    double subtotalPedido = cantidad * precios[indice];
                    System.out.printf("Subtotal de este pedido: $%.2f\n", subtotalPedido);
                } else {
                    System.out.println("La cantidad debe ser mayor a 0.");
                }
            } else if (opcion == 0) {
                continuar = false;
            } else {
                System.out.println("Opción no válida. Intente nuevamente.");
            }
        }

        // Construcción de la cadena acumuladora final
        for (int i = 0; i < productos.length; i++) {
            if (tazasCompradas[i] > 0) {
                double valorCancelar = tazasCompradas[i] * precios[i];
                totalPagar += valorCancelar;

                cadenaAcumuladora += String.format("  %s (%d t), valor a cancelar $%.2f\n",
                        productos[i], tazasCompradas[i], valorCancelar);
            }
        }

        cadenaAcumuladora += String.format("\nTotal a pagar: %.2f", totalPagar);
        System.out.println("\n" + cadenaAcumuladora);

        entrada.close();
    }
}
