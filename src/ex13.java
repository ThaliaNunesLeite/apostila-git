import java.util.Scanner;
public class ex13 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

       System.out.printf("Digite o dia: ");
       int dia = sc.nextInt();
       System.out.printf("Digite o mes: ");
       int mes = sc.nextInt();
       System.out.printf("Digite o ano: ");
       int ano = sc.nextInt();


       if (ano % 4 == 0 && ano % 100 != 0 || ano % 400 == 0) {
             System.out.printf("A data %d/%d/%d é valida", dia,mes,ano);
       } else {
        System.out.printf("A data %d/%d/%d é invalida", dia,mes,ano);
       }
        sc.close();
    }    
}
