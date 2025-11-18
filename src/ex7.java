import java.util.Scanner;

public class ex7 {
       public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        double nota1;
        double nota2;
        double media;

        System.out.println("Digite a primeira nota");
        nota1 = sc.nextDouble();
        System.out.println("Digite a segunda nota");
        nota2 = sc.nextDouble();

        media = (nota1 + nota2)/2;

        if (media >= 9){ // 9 a 10
            System.out.println("A sua média é " + media + " com o conceito A");
        } else if (media >= 7.5){ // 7.5 a 8.9
            System.out.println("A sua média é " + media + " com o conceito B");
        } else if (media >= 6.0){ // 6.0 a 7.4
            System.out.println("A sua média é " + media + " com o conceito C");
        } else if (media >= 4){ // 4 a 5.9
            System.out.println("A sua média é " + media + " com o conceito D");
        }  else {
            System.out.println("A sua média é " + media + " com o conceito E");
        }         

         sc.close();

       }
}
