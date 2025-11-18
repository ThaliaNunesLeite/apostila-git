
import java.util.Scanner;

/* Exercício 01: Faça um programa para a leitura de duas notas parciais de um aluno. O programa deve calcular a média alcançada por aluno e apresentar:
A mensagem "Aprovado", se a média alcançada for maior ou igual a sete;
A mensagem "Reprovado", se a média for menor do que sete;
A mensagem "Aprovado com Distinção", se a média for igual a dez. */

public class ex1 {
    public static void main(String[] args) throws Exception {

		Scanner sc = new Scanner(System.in);

		double nota1,nota2,media;

        System.out.println("Digite a primeira nota");
		nota1 = sc.nextFloat();

		System.out.println("Digite a segunda nota");
		nota2 = sc.nextFloat();


		media = (nota1 + nota2)/2;

		if (media >= 7) {

			System.out.println("Aprovado com a média: " + media);
		} else if (media < 7) {

			System.out.println("Reprovado com a média: " + media);

		} else if (media == 10){
			System.out.println("Aprovado com Distinção com a média " + media);
            
		}
           sc.close();

		


     
}
}

    

