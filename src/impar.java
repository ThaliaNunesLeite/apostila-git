import java.util.Scanner;

public class impar {

    public static void main (String[] args) throws Exception {
             Scanner teclado = new Scanner(System.in);

        // Solicita o valor da compra ao usuário
        System.out.print("Digite o valor da compra: ");
        double valorCompra = teclado.nextDouble();

        double desconto;

        
        desconto =  (valorCompra > 300.0) ? valorCompra * 0.10 : valorCompra * 0.05;
       

        // Exibe o valor do desconto calculado
        System.out.println("Desconto aplicado: R$ " + desconto);

        teclado.close();
    }
}
    
    

