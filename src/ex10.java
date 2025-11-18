// Exercício 10: Leia um valor e apresente uma frase que diga se o número é: par ou ímpar e positivo ou negativo. 
//Caso o valor seja 0, mostre a mensagem: Onúmero digitado é neutro.
import java.util.Scanner;
public class ex10 {
      public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int numero;
       
         System.out.println("Digite um numero");
        numero = sc.nextInt();

        if (numero == 0) {
            System.out.println("O número digitado é neutro."); 
        }else  if (numero % 2 == 0) {            
             System.out.println("par");
        } else  {
           System.out.println("impar");
            

        } if (numero > 0){
            System.out.println("positivo");
             

        } else if (numero < 0) {
           System.out.println("negativo"); 
            
        } 
            sc.close();


      }
    
}
