import java.util.Scanner;
import java.lang.Math;

public class figuras {
    static double area;
    static double largura, altura;
    static int opcao;
    

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);        

        exibirMenu();                 

        try {
            opcao = opcao1(teclado,"digite o numero da aopção desejada");

            switch (opcao) {
                case 1:
                    calculoCirculo(teclado);

                    break;
                case 2:
                    calculoRetangulo(teclado);

                    break;
                case 3:
                    calculoTriangulo(teclado);

                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } catch (Exception e) {
            System.out.println("Opção inválida.");
        }
        teclado.close();
    }

    static int opcao1(Scanner teclado, String mensagem) {
        int numero = 0;
        System.out.print(mensagem);

         numero = teclado.nextInt();
         return numero;

    }

    static void exibirMenu() {
        System.out.println("== Sistema para cálculo da área de figuras geométricas ==\n");
        System.out.println("1 - Círculo");
        System.out.println("2 - Retângulo");
        System.out.println("3 - Triângulo\n");
    }

    static void calculoCirculo(Scanner teclado) {
        double raio;

        try {
            System.out.print("Digite o valor do raio da circunferencia em metros: ");
            raio = teclado.nextDouble();

            area = 3.14159 * raio * raio;
            System.out.println("Área do círculo: " + Math.round(area));

        } catch (Exception e) {
            System.out.println("Valor inválido para o raio.");
        }

    }

    static void calculoRetangulo(Scanner teclado) {

        System.out.print("Digite a largura do retangulo: ");
        largura = teclado.nextDouble();

        System.out.print("Digite a altura do retangulo: ");
        altura = teclado.nextDouble();

        area = largura * altura;

        System.out.println("Área do retângulo: " + area + " metros");

    }

    static void calculoTriangulo(Scanner teclado) {


        double base;

        System.out.print("Digite a base do triângulo: ");
        base = teclado.nextDouble();
        System.out.print("Digite a altura do triângulo: ");
        altura = teclado.nextDouble();

        area = (base * altura) / 2;

        System.out.println("Área do triângulo: " + area + " metros");

    }
 
}

