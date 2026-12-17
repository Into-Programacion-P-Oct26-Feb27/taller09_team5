/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;
import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio07 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        double[] numeros = new double[10];
        double suma = 0.0;
        double promedio;

      
        for (int i = 0; i < numeros.length; i++) {
            System.out.printf("Ingrese el número %d: ", (i + 1));
            numeros[i] = entrada.nextDouble();
            suma += numeros[i];
        }

      
        promedio = suma / numeros.length;
        System.out.printf("\nPromedio numérico: %.2f\n\n", promedio);

        
        for (int i = 0; i < numeros.length; i++) {
            double diferencia = numeros[i] - promedio;
            System.out.printf("Número: %.2f | Diferencia respecto al promedio: %.2f\n",
                    numeros[i], diferencia);
        }

        entrada.close();
    }

}
