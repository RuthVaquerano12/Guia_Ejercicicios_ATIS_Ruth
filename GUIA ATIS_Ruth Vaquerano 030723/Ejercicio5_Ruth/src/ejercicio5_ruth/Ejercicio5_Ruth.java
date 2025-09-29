/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejercicio5_ruth;

import java.util.Scanner;


/**
 *
 * @author Ruth Vaquerano
 */
public class Ejercicio5_Ruth {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
            int opcion;

            do {
                System.out.println("\n=====================");
                System.out.println("       FACTORIAL");
                System.out.println("=====================");

                System.out.println("1. Calcular factorial");
                System.out.println("2. Salir");

                System.out.print("\nSelecciona una opción: ");
                opcion = entrada.nextInt();

                switch (opcion) {
                    case 1:
                        System.out.print("\nIngresa un número entero: ");
                        int n = entrada.nextInt();

                        if (n < 0) {
                            System.out.println("Error: No se puede calcular el factorial de un número negativo.");
                        } else {
                            long factorial = 1;
                            for (int i = 1; i <= n; i++) {
                                factorial *= i;
                            }
                            System.out.println("El factorial de " + n + " es: " + factorial);
                        }
                        break;

                    case 2:
                        System.out.println("\nGracias por usar el servicio :)");
                        break;

                    default:
                        System.out.println("Opción inválida. Intenta de nuevo.");
                }
                
                System.out.print("");
            } while (opcion != 2);
    }
    
}
