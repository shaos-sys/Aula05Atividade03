
// Hélio Cassimiro de Souza Neto
// Matrícula: 1261940735

import java.util.Scanner;

public class App {
     public static void main(String[] args) throws Exception {
     Scanner scan = new Scanner(System.in);

     System.out.println("Digite o primeiro número: ");
     double num01 = scan.nextDouble();

     System.out.println("Digite o segundo número: ");
     double num02 = scan.nextDouble();

     System.out.println("OPERAÇÃO - 1: Soma, 2: Subtração, 3: Multiplicação, 4: Divisão.");
     int operador = scan.nextInt();
     
     switch (operador) {
         case 1:
            System.out.println("Escolha: 1");
            System.out.println("Resultado: " + (num01 + num02));            
            break;

         case 2:
            System.out.println("Escolha: 2");
            System.out.println("Resultado: " + (num01 - num02));
            break;

         case 3: 
            System.out.println("Escolha: 3");
            System.out.println("Resultado: " + (num01 * num02));
            
         case 4:
             if (num02 != 0) {
                System.out.println("Escolha: 4");
                System.out.println("Resultado: " + (num01 / num02));    

             } else {
                System.out.println("ERRO: Divisão por 0 não é permitido.");
             }
             break;
    
                 default:
                 System.out.println("Operação inválida.");
                 break;

              }  scan.close();    
            }
          }
