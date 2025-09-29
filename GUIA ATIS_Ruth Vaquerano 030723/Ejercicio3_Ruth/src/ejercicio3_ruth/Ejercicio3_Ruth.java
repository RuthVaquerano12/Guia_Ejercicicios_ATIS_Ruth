/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejercicio3_ruth;

import java.util.Scanner;

/**
 *
 * @author Ruth Vaquerano
 */
public class Ejercicio3_Ruth {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
            int opcion;

            do {
                System.out.println("\n=====================");
                System.out.println("    NUMEROS PRIMOS");
                System.out.println("=====================");

                System.out.println("1. Verificar número primo");
                System.out.println("2. Salir");

                System.out.print("\nSelecciona una opción: ");
                opcion = entrada.nextInt();

                switch (opcion) {
                    case 1:
                        System.out.print("\nIngresa un número: ");
                        int numero = entrada.nextInt();
                        boolean numPrimo = true;

                        if (numero <= 1) {
                            numPrimo = false;
                        } else {
                            for (int i = 2; i <= Math.sqrt(numero); i++) {
                                if (numero % i == 0) {
                                    numPrimo = false;
                                    break;
                                }
                            }
                        }

                        if (numPrimo) {
                            System.out.println(numero + " es un número primo.");
                        } else {
                            System.out.println(numero + " no es un número primo.");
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
