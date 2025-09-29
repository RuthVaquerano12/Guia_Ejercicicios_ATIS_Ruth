/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejercicio1_ruth;

import java.util.Scanner;

/**
 *
 * @author Ruth Vaquerano
 */
public class Ejercicio1_Ruth {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
          
         
          double saldo = 500.00;
          int opcion;
          
          do{
              
              System.out.println("\n=====================");
              System.out.println("CAJERO AUTOMATICO");
              System.out.println("=====================");

              System.out.println("\n1. Consultar saldo");
              System.out.println("2. Depositar");
              System.out.println("3. Retirar");
              System.out.println("4. Salir");
              
              System.out.print("\nSelecciona una opcion: ");
              opcion = entrada.nextInt();
              
              switch(opcion){
                  case 1:
                      System.out.printf("\nSaldo actual: %.2f%n", saldo);
                      break;
                  case 2:
                      System.out.print("\nIngrese la cantidad a depositar: $");
                      double deposito = entrada.nextDouble();
                      if (deposito > 0){
                          saldo += deposito;
                          System.out.printf("\nDeposito exitoso. Nuevo saldo: %.2f%n", saldo);
                      }else{
                          System.out.printf("\nCantidad invalida");
                      }
                      break;
                  case 3:
                      System.out.printf("\nIngrese la cantidad a retirar: $");
                      double retiro = entrada.nextDouble();
                      if(retiro > 0 && retiro <= saldo){
                          saldo -= retiro;
                          System.out.printf("\nRetiro exitoso. Nuevo saldo: %.2f%n", saldo);
                      }else{
                          System.out.print("\nCantidad invalida o fondos insuficientes");
                      }
                      break;
                  case 4:
                      System.out.print("\nGracias por usar el servicio :)");
                      break;
                  default:
                      System.out.print("\nOpcion invalida. Intenta de nuevo.");
                      
                      
              }
              System.out.print("");
          }while(opcion != 4);
    }
    
}
