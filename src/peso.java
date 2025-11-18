import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class peso {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double peso = 0,altura = 0,imc = 0;
         
        try {       // Tratamento de exceções 

        System.out.println("Digite seu peso");
        peso = sc.nextDouble();

        System.out.println("Digite sua altura");
        altura = sc.nextDouble();

        } catch (InputMismatchException  e) {
         System.out.println("Erro: O programa só aceita números");
           
        }catch (NoSuchElementException e) {
            System.out.println("Erro: Tentou acessar algo que não existe mais.");
        }catch (IllegalStateException e) {
         System.out.println("Erro: o programa tentou usar algo na hora errada.");
            
        }catch (Exception e) {
         System.out.println("Error, tente de novo.");
           
        } 
    
          
        imc = peso / (altura * altura);

         if (imc < 18.5){
            System.out.printf(" Você tem %.2f de imc então está abaixo do peso\n", imc);

         } else if (imc >= 18.5 && imc <= 24.9) {
            System.out.printf(" Você tem %.2f de imc então está com peso normal\n", imc);

         }else if (imc >= 25.0 && imc <= 29.9) {
            System.out.printf(" Você tem %.2f de imc então está com sobrepeso\n", imc);;

         }else if (imc >= 30 && imc <= 34.9) {
            System.out.printf(" Você tem %.2f de imc então está com obesidade grau I\n", imc);

         }else if (imc >= 35 && imc <= 39.9) {
            System.out.printf(" Você tem %.2f de imc então está com Obesidade grau II\n", imc);
         } else {
            System.out.printf(" Você tem %.2f de imc então está com obesidade mórbida\n", imc);
         }

         sc.close();

        }
    }


