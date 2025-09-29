/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejercicio6_ruth;

import java.util.Scanner;

/**
 *
 * @author Ruth Vaquerano
 */
public class Ejercicio6_Ruth {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
            int opcion;

            do {
                System.out.println("\n====================================");
                System.out.println("   ESTADÍSTICAS DE CALIFICACIONES");
                System.out.println("====================================");

                System.out.println("1. Ingresar notas y calcular estadísticas");
                System.out.println("2. Salir");

                System.out.print("\nSelecciona una opción: ");
                opcion = entrada.nextInt();

                switch (opcion) {
                    case 1:
                        System.out.print("Ingresa la cantidad de estudiantes: ");
                        int N = entrada.nextInt();

                        if (N <= 0) {
                            System.out.println("Debes ingresar un número mayor que 0.");
                            break;
                        }

                        double[] notas = new double[N];
                        double suma = 0;
                        double notaMax = Double.MIN_VALUE;
                        double notaMin = Double.MAX_VALUE;

                        for (int i = 0; i < N; i++) {
                            System.out.print("Ingresa la nota del estudiante " + (i + 1) + ": ");
                            notas[i] = entrada.nextDouble();

                            suma += notas[i];

                            if (notas[i] > notaMax) {
                                notaMax = notas[i];
                            }

                            if (notas[i] < notaMin) {
                                notaMin = notas[i];
                            }
                        }

                        double promedio = suma / N;

                        System.out.println("\nResultados:");
                        System.out.println("Promedio general: " + promedio);
                        System.out.println("Nota más alta: " + notaMax);
                        System.out.println("Nota más baja: " + notaMin);
                        break;

                    case 2:
                        System.out.println("Gracias por usar el servicio :)");
                        break;

                    default:
                        System.out.println("Opción inválida. Intenta de nuevo.");
                }
                System.out.print("");
            } while (opcion != 2);
    }
    
}
