/* Exercício 02: Um posto está vendendo combustíveis com a seguinte tabela de descontos:
Álcool:
- até 20 litros, desconto de 3% por litro
- acima de 20 litros, desconto de 5% por litro

Gasolina:
- até 20 litros, desconto de 4% por litro
- acima de 20 litros, desconto de 6% por litro

Escreva um algoritmo que leia o número de litros vendidos, o tipo de combustível como um número inteiro
 (codificado da seguinte forma: 1 - álcool, 2 - gasolina), calcule e imprima o valor a ser pago pelo cliente
  sabendo-se que o preço do litro da gasolina é R$ 5,50 e o preço do litro do álcool é R$ 3,90. */
import java.util.Scanner;
public class ex2 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int opcao;
        double alcool = 3.90;
        double gasolina = 5.50;        
        double litros;
        double calculoAlcool;
        double calculoDesconto = 0;
        double calculoGasolina;

        System.out.println("Digite a quantidade de litros: ");
        litros = sc.nextDouble();

       System.out.println("ESCOLHA A OPÇÃO:    1 - ÁLCOOL    2 - GASOLINA ");

        System.out.println("Digite a opção: ");
        opcao = sc.nextInt();

        
        if ( opcao == 1 && litros <= 20) {
           calculoAlcool = (litros * alcool) ;  
           calculoDesconto =  calculoAlcool - (calculoAlcool * 0.03) ;     

        }  else if ( opcao == 1 && litros > 20) {
             calculoAlcool = (litros * alcool);  
             calculoDesconto =  calculoAlcool - (calculoAlcool * 0.05) ; 


            } else  if (opcao == 2 && litros <=20) {
            calculoGasolina = (litros * gasolina) ;  
           calculoDesconto =  calculoGasolina - (calculoGasolina * 0.04) ;     

        }  else  if ( opcao == 2 && litros > 20) {
             calculoGasolina = (litros * gasolina);  
             calculoDesconto =  calculoGasolina - (calculoGasolina * 0.06) ;   
               }  



          //* ajustar código: diminuir as variaveis de gasolina e alcool e tentar fazer diferente utilizando outras funções, colocar tratamento de excessões, no primeiro tbm

        System.out.printf("o valor com desconto ficou: %.2f\n  " , calculoDesconto);
        sc.close();
         
        




    }    
}
