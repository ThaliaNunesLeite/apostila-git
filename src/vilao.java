import java.security.SecureRandom;
import java.util.Scanner;
public class vilao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SecureRandom sorteio = new SecureRandom();
        
        
        System.out.println("------------------------");
        System.out.println("DIGITE AS OPÇÕES ABAIXO:");
        System.out.println("1 - ATACAR");
        System.out.println("2 - DEFENDER");
        System.out.println("3 - FUGIR");
        System.out.println("------------------------");

        try {          
       
      
        System.out.println("Escolha uma opção");
        int escolhaSistema = 1 + sorteio.nextInt(3);
        int escolha = sc.nextInt();
       
        switch (escolha) {
            case 1:
            System.out.println("O Herói atacou");                
                break;
            case 2:
                System.out.println("O Herói se defendeu");
                break;
            case 3:
                System.out.println("O Herói fugiu");
                break;        
            default:
            System.out.println("Opção inválida, digite outro número");
            
                return;
        }
         switch (escolhaSistema) {
            case 1:
                System.out.println("O vilão atacou");
                break;
            case 2:
                System.out.println("O vilão se defendeu");
                break;
            case 3:
               System.out.println("O vilão fugiu");
                break;
         }
    if (escolha == 1 && escolhaSistema == 1) {
            System.out.println("Os dois se ferem!");
        } else if (escolha == 1 && escolhaSistema == 2) {
            System.out.println("O vilão bloqueia seu ataque!");
        } else if (escolha == 1 && escolhaSistema == 3) {
            System.out.println("Você acerta o vilão pelas costas!");
        } else if (escolha == 2 && escolhaSistema == 1) {
            System.out.println("Você bloqueia o ataque do vilão!");
        } else if (escolha == 2 && escolhaSistema == 2) {
            System.out.println("Ambos ficam em posição defensiva... ninguém se fere.");
        } else if (escolha == 2 && escolhaSistema == 3) {
            System.out.println("O vilão foge enquanto você se protege.");
        } else if (escolha == 3 && escolhaSistema == 1) {
            System.out.println("Você escapa por pouco do ataque!");
        } else if (escolha == 3 && escolhaSistema == 2) {
            System.out.println("Você foge com sucesso, o vilão nem tenta seguir.");
        } else if (escolha == 3 && escolhaSistema == 3) {
            System.out.println("Ambos fogem... ninguém vence.");
        } else {
            System.out.println("Ação inválida! Escolha entre 1, 2 ou 3.");
        }
        System.out.println("Número sorteado do vilão: " + escolhaSistema);
         } catch (Exception e) {
           System.out.println("Tente novamente");
        }

        sc.close();
        





    }
    
}
