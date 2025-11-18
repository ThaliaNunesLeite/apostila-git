
/*Exercício 04: Um empresa resolveu dar um aumento de salário aos seus colaboradores e lhe contraram para desenvolver o programa que calcularáos reajustes.
 Faça um programa que recebe o salário de um colaborador e faça o reajuste segundo o seguinte critério, baseado no salário atual:

- salários até R$ 280,00 (incluindo) : aumento de 20%

- salários entre R$ 280,00 e R$ 700,00: aumento de 15%

- salários entre R$ 700,00 e R$ 1500,00: aumento de 10%

- salários de R$ 1500,00 em diante: aumento de 5%

Após o aumento ser realizado, informe na tela:

- o salário antes do reajuste;

- o percentual de aumento aplicado;

- o valor do aumento;

- o novo salário, após o aumento. */
import java.util.Scanner;

public class ex4 {
    static double salario;
    static double aumento;
    static double percentual = 0;
    static double salarioAtual;

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        double salario = 0;
        

        salarioAtual = digitarSalario(sc, "Digite o seu salário");

        condicional();        

        System.out.printf(
                "o Salário antes do reajuste é %.2f, percentual de aumento é %.0f porcento e o novo salario é %.2f\n",
                salarioAtual, percentual, aumento);

        sc.close();

    }

    static Double digitarSalario(Scanner sc, String mensagem) {
        System.out.println(mensagem);
        salario = sc.nextDouble();
        return salario;
    }

    static void condicional(){
if (salarioAtual <= 280) {
            aumento = salarioAtual * 1.20;
            percentual = 20;

        } else if (salarioAtual > 280 && salarioAtual <= 700) {
            aumento = salarioAtual * 1.15;
            percentual = 15;

        } else if (salarioAtual > 700 && salarioAtual <= 1500) {
            aumento = salarioAtual * 1.10;
            percentual = 10;

        } else {
            aumento = salarioAtual * 1.05;
            percentual = 5;

        }
    }
}