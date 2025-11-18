
/*Exercício 03: Uma loja de venda de frutas está vendendo frutas com a seguinte tabela de preços:

- Até 5 Kg: Morango R$ 2,50 por Kg e Maçã R$ 1,80 por Kg
- Acima de 5 Kg: Morango R$ 2,20 por Kg e Maçã R$ 1,50 por Kg


Se o cliente comprar mais de 8 Kg em frutas ou o valor total da compra ultrapassar R$ 25,00, receberá ainda um desconto de 10% sobre este total.
 Escreva um algoritmo para ler a quantidade (em Kg) de morangos e a quantidade (em Kg) de maças adquiridas e escreva o valor a ser pago pelo cliente.*/
 import java.util.Scanner;

public class ex3 {
    public static void main(String[] args) throws Exception {
          Scanner sc = new Scanner(System.in);
          double morangos;
          double maca;
          double valorMorango  = 0;
          double valorMaca  = 0;
          double somakg;
          double valorTotal;
          

          System.out.println("Digite a quantidades e KG do morango a ser comprado");
          morangos = sc.nextDouble();
          System.out.println("Digite a quantidades e KG da maça a ser comprado");
          maca = sc.nextDouble();           
           
            
          if (morangos <= 5) {
          valorMorango  = morangos * 2.50;
          } else {
          valorMorango  = morangos * 2.20;
          } if (maca <= 5) {
          valorMaca  = maca * 1.80;
          } else {
          valorMaca  = maca * 1.50;
          } 
           somakg = morangos +  maca;
           valorTotal = valorMorango + valorMaca ;

          if (somakg > 8 || valorTotal > 25){

            valorTotal = valorTotal * 0.9;       
             
          }

        System.out.printf("Quantidade comprada: Morangos = %.2f Kg, Maçãs = %.2f Kg%n", morangos, maca);
        System.out.printf("Valor: Morangos = R$ %.2f, Maçãs = R$ %.2f%n", valorMorango, valorMaca);
        System.out.printf("Valor total a pagar (com desconto se aplicável): R$ %.2f%n", valorTotal);
        
        sc.close();
    }    
}
