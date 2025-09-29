/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejercicio8_ruth;

import java.util.Scanner;
import java.util.ArrayList;


/**
 *
 * @author Ruth Vaquerano
 */
public class Ejercicio8_Ruth {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        ArrayList<String> nombres = new ArrayList<>();
        ArrayList<Double> precios = new ArrayList<>();
        ArrayList<Integer> cantidades = new ArrayList<>();

        int opcion;

        do {
            System.out.println("\n===========================");
            System.out.println("     SISTEMA INVENTARIO");
            System.out.println("===========================");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos registrados");
            System.out.println("3. Calcular valor total del inventario");
            System.out.println("4. Salir");
            System.out.print("\nSelecciona una opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    entrada.nextLine();
                    System.out.print("Ingrese nombre del producto: ");
                    String nombre = entrada.nextLine();

                    System.out.print("Ingrese precio del producto: ");
                    double precio = entrada.nextDouble();

                    System.out.print("Ingrese cantidad del producto: ");
                    int cantidad = entrada.nextInt();

                    nombres.add(nombre);
                    precios.add(precio);
                    cantidades.add(cantidad);

                    System.out.println("Producto registrado con éxito.");
                    break;

                case 2:
                    if (nombres.isEmpty()) {
                        System.out.println("No hay productos registrados.");
                    } else {
                        System.out.println("\n--- Productos Registrados ---");
                        for (int i = 0; i < nombres.size(); i++) {
                            System.out.println("Producto: " + nombres.get(i) +
                                               " | Precio: $" + precios.get(i) +
                                               " | Cantidad: " + cantidades.get(i));
                        }
                    }
                    break;

                case 3:
                    if (nombres.isEmpty()) {
                        System.out.println("No hay productos en el inventario.");
                    } else {
                        double total = 0;
                        for (int i = 0; i < nombres.size(); i++) {
                            total += precios.get(i) * cantidades.get(i);
                        }
                        System.out.println("Valor total del inventario: $" + total);
                    }
                    break;

                case 4:
                    System.out.println("Gracias por usar el sistema :)");
                    break;

                default:
                    System.out.println("Opción inválida. Intenta de nuevo.");
            }
        } while (opcion != 4);

        entrada.close();
        
    }
    
}
