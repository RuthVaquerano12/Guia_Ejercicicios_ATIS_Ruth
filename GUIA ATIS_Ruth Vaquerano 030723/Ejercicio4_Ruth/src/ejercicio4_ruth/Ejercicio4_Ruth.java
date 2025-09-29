/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejercicio4_ruth;

import java.util.Scanner;

/**
 *
 * @author Ruth Vaquerano
 */
public class Ejercicio4_Ruth {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
            int opcion;

            do {
                System.out.println("\n=======================");
                System.out.println("    SERIE FIBONACCI");
                System.out.println("=======================");

                System.out.println("1. Mostrar serie");
                System.out.println("2. Salir");

                System.out.print("\nSelecciona una opción: ");
                opcion = entrada.nextInt();

                switch (opcion) {
                    case 1:
                        System.out.print("Ingresa la cantidad de términos a mostrar: ");
                    int n = entrada.nextInt();

                    if (n <= 0) {
                        System.out.println("Debes ingresar un número mayor que 0.");
                    } else {
                        long a = 0;
                        long b = 1;

                        System.out.println("Los " + n + " primeros términos de la serie Fibonacci son:");
                        for (int i = 1; i <= n; i++) {
                            System.out.print(a + " ");
                            long siguiente = a + b;
                            a = b;
                            b = siguiente;
                        }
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
