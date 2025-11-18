import java.util.Scanner;
public class ex8 {
    public static void main(String[] args) throws Exception {
            Scanner sc = new Scanner(System.in);
            int lado1,lado2,lado3;


            System.out.println("Digite o lado 1 do triangulo");
            lado1 = sc.nextInt();
            System.out.println("Digite o lado 2 do triangulo");
            lado2 = sc.nextInt();
            System.out.println("Digite o lado 3 do triangulo");
            lado3 = sc.nextInt();

            if (lado1 < lado2 + lado3 && lado2 < lado1 + lado3 && lado3 < lado1 + lado2){

                if (lado1 == lado2 && lado2 == lado3){
                    System.out.println("Triângulo Equilátero: três lados iguais");

                } else if (lado1 == lado2  || lado2 == lado3 || lado1 == lado3){
                    System.out.println("Triângulo Isósceles: quaisquer dois lados iguais");

                } else if (lado1 != lado2 && lado2 != lado3 && lado1 != lado2) {
                    System.out.println("Triângulo Escaleno: três lados diferentes");
                }
            } else {
                System.out.println("Não é um triangulo");
            }
          sc.close();
    }    
}
