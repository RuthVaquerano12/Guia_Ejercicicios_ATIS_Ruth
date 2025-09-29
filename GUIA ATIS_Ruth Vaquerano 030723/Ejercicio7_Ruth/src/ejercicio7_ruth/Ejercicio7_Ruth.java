/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejercicio7_ruth;

import java.util.Scanner;
import java.util.Random;
/**
 *
 * @author Ruth Vaquerano
 */
public class Ejercicio7_Ruth {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
            Scanner entrada = new Scanner(System.in);
            Random random = new Random();
            int opcion;

            do {
                System.out.println("\n========================");
                System.out.println("   ADIVINAR EL NÚMERO");
                System.out.println("========================");
                
                System.out.println("1. Adivinar número");
                System.out.println("2. Salir");
                
                System.out.print("\nSelecciona una opción: ");
                opcion = entrada.nextInt();

                switch (opcion) {
                    case 1:
                        int numSecreto = random.nextInt(100) + 1; 
                        int intento, contador = 0;

                        System.out.println("\nHe pensado un número entre 1 y 100. ¡Adivínalo!");

                        do {
                            System.out.print("\nIngresa tu número: ");
                            intento = entrada.nextInt();
                            contador++;

                            if (intento > numSecreto) {
                                System.out.println("Demasiado alto");
                            } else if (intento < numSecreto) {
                                System.out.println("Demasiado bajo");
                            } else {
                                System.out.println("\n¡Felicidades! Lo lograste en " + contador + " intentos.");
                            }

                        } while (intento != numSecreto);
                        break;

                    case 2:
                        System.out.println("Gracias por usar el servicio :)");
                        break;

                    default:
                        System.out.println("Opción inválida. Intenta de nuevo.");
                }
            } while (opcion != 2);

            entrada.close();
    }
    
}
