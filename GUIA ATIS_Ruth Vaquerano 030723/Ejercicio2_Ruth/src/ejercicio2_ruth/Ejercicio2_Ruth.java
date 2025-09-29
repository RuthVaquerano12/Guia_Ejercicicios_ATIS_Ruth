/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejercicio2_ruth;

import java.util.Scanner;

/**
 *
 * @author Ruth Vaquerano
 */
public class Ejercicio2_Ruth {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
          
        
          int numero1, numero2, opcion;
          
          do{
              
              System.out.println("\n=========================");
              System.out.println("   CALCULADORA AVANZADA");
              System.out.println("=========================");
              
              System.out.println("\n1. Suma");
              System.out.println("2. Resta");
              System.out.println("3. Multiplicación");
              System.out.println("4. División");
              System.out.println("5. Potencia");
              System.out.println("6. Raíz cuadrada");
              System.out.println("7. Salir");

              
              System.out.print("\nSelecciona una opcion: ");
              opcion = entrada.nextInt();
              
              switch(opcion){
                  case 1: //suma
                    System.out.print("\nIngresa el primer número: ");
                    numero1 = entrada.nextInt();
                    System.out.print("Ingresa el segundo número: ");
                    numero2 = entrada.nextInt();
                    System.out.println("\nResultado de la suma: " + (numero1 + numero2));
                      break;
                      
                  case 2: //resta
                    System.out.print("\nIngresa el primer número: ");
                    numero1 = entrada.nextInt();
                    System.out.print("Ingresa el segundo número: ");
                    numero2 = entrada.nextInt();
                    System.out.println("\nResultado de la resta: " + (numero1 - numero2));                     
                      break;
                      
                  case 3: //multiplicacion
                    System.out.print("\nIngresa el primer número: ");
                    numero1 = entrada.nextInt();
                    System.out.print("Ingresa el segundo número: ");
                    numero2 = entrada.nextInt();
                    System.out.println("\nResultado de la multiplicación[: " + (numero1 * numero2));                     
                      break;
                      
                   case 4: //division
                    System.out.print("\nIngresa el dividendo: ");
                    numero1 = entrada.nextInt();
                    System.out.print("Ingresa el divisor: ");
                    numero2 = entrada.nextInt();
                    if (numero2 == 0) {
                        System.out.println("Error: No se puede dividir entre 0.");
                    } else {
                        System.out.println("\nResultado de la división: " + ((double) numero1 / numero2));
                    } 
                      break;  
                      
                   case 5: //potencia
                    System.out.print("\nIngresa la base: ");
                    numero1 = entrada.nextInt();
                    System.out.print("Ingresa el exponente: ");
                    numero2 = entrada.nextInt();
                    System.out.println("\nResultado de la potencia: " + Math.pow(numero1, numero2));
                      break;
                     
                   case 6: //raiz
                    System.out.print("\nIngresa el número: ");
                    numero1 = entrada.nextInt();
                    if (numero1 < 0) {
                        System.out.println("Error: No se puede calcular la raíz de un número negativo.");
                    } else {
                        System.out.println("\nResultado de la raiz: " + Math.sqrt(numero1));
                    }  
                      break;
                      
                    case 7: //salir del programa
                      System.out.print("\nGracias por usar el servicio :)");
                      break;
                      
                    default:
                      System.out.println("\nOpcion invalida. Intenta de nuevo.");
                      
                      
              }
              System.out.print("");
          }while(opcion != 7);
    }
    
}
