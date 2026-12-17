/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package paquete01;
import java.util.Scanner;
/**
 *
 * @author usuario
 */
public class Ejercicio {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int limite;
        String marca;
        String letraInicial;
        String mensajeFinal = "";

        System.out.println("Ingrese el número de marcas de vehículos a registrar:");
        limite = entrada.nextInt();
        entrada.nextLine(); // Limpiar el buffer del teclado

        
        String[] marcas = new String[limite];

        int contador = 0;

        
        while (contador < limite) {
            System.out.printf("Ingrese la marca de vehículo (%d de %d):\n",
                    contador + 1, limite);
            marca = entrada.nextLine();

            
            letraInicial = marca.substring(0, 1).toUpperCase();

            
            if (letraInicial.equals("A") || letraInicial.equals("C") || letraInicial.equals("T")) {
                System.out.println("Marca no válida (no se permiten marcas que inicien con A, C o T). Intente de nuevo.");
            } else {
                marcas[contador] = marca;
                contador = contador + 1;
            }
        }

        
        mensajeFinal = String.format("%s\nMarcas de vehículos registradas:\n", mensajeFinal);
        for (int i = 0; i < marcas.length; i++) {
            mensajeFinal = String.format("%s%d. %s\n",
                    mensajeFinal,
                    i + 1,
                    marcas[i]);
        }

        System.out.printf("%s", mensajeFinal);
    }
}
