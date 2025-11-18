import java.util.Scanner;

public class somasub {
    static int numero;
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);


        
         digitarNumero(teclado, "Digite o número");
        

        System.out.println("\nTabuada do + e - para o numero " + numero);

        calcularSomaSubtracao(numero, 0);
        calcularSomaSubtracao(numero, 1);
        calcularSomaSubtracao(numero, 2);
        calcularSomaSubtracao(numero, 3);
        calcularSomaSubtracao(numero, 4);
        calcularSomaSubtracao(numero, 5);
        calcularSomaSubtracao(numero, 6);
        calcularSomaSubtracao(numero, 7);
        calcularSomaSubtracao(numero, 8);
        calcularSomaSubtracao(numero, 9);

        System.out.println("\nTabuada do * e / para o numero " + numero);

        calcularMultiplicacaoDivisao(numero, 0);
        calcularMultiplicacaoDivisao(numero, 1);
        calcularMultiplicacaoDivisao(numero, 2);
        calcularMultiplicacaoDivisao(numero, 3);
        calcularMultiplicacaoDivisao(numero, 4);
        calcularMultiplicacaoDivisao(numero, 5);
        calcularMultiplicacaoDivisao(numero, 6);
        calcularMultiplicacaoDivisao(numero, 7);
        calcularMultiplicacaoDivisao(numero, 8);
        calcularMultiplicacaoDivisao(numero, 9);

        teclado.close();
    }

    static void calcularSomaSubtracao(int valor1, int valor2) {

        System.out.printf("%d + %d = %d \t\t %d - %d = %d%n", valor1,valor2, valor1 + valor2, valor1,valor2,Math.abs(valor1 - valor2));
    }

    static void calcularMultiplicacaoDivisao(int valor1, int valor2) {


        if (valor2 == 0) {
            System.out.printf("%d * %d = %d \t\t %d / %d = não existe divisão por 0%n", valor1, valor2, valor1 * valor2, valor1, valor2);
        } else

            System.out.printf("%d * %d = %d \t\t %d / %d = %.2f%n", valor1,valor2, valor1 * valor2, valor1,valor2,
                    (double)valor1 / valor2);
    }
     static int  digitarNumero (Scanner teclado, String mensagem) {
        System.out.print(mensagem);
         numero = teclado.nextInt();

      return numero;
    }
}
