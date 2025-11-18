
//Escreva um algoritmo em Java que leia o valor de uma compra e o código de pagamento informado pelo cliente.
//Com base nesse código, o programa deverá calcular e mostrar o valor final a ser pago e, quando for o caso,
// o valor de cada parcela.
//Os códigos de pagamento são os seguintes:
import java.util.Scanner;

public class pg {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double preco = 0;
        double parcela;
        double valor;
        int cod = 0;

        System.out.println("Digite o valor do produto");
         valor = sc.nextDouble();

        exibirMenu();

        System.out.println("Digite o numero do código");
         cod = sc.nextInt();
        

        

        switch (cod) {
            case 1:
                preco = valor - (valor * 0.08);
                break;

            case 2:
                preco = valor - (valor * 0.04);
                break;

            case 3:
                 preco = valor/2;
                 System.out.println("o valor da parcela em 2x fica" + preco);
                break;

            case 4:
                preco = (valor * 0.08) + valor;
                parcela = preco / 4;
                System.out.println("O valor da parcela fica " + parcela + " reais em 4x");
                break;

            default:
                break;
        }
        System.out.println("o Valor total fica " + valor);
        sc.close();

    }


    static void exibirMenu() {    
        System.out.println("FORMA DE PAGAMENTO");
        System.out.println("Digite 1 - À vista, com 8% de desconto");
        System.out.println("Digite 2 - À vista no cartão, com 4% de desconto");
        System.out.println("Digite 3 - Em 2x, preço normal (sem juros)");
        System.out.println("Digite 4 - Em 4x, com 8% de acréscimo");
    }

    


    

  

    
}
