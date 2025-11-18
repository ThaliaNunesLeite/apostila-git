import java.util.ArrayList;
import java.util.Scanner;

public class Inicio {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int opcao = 0;
    ArrayList<Listas> listasitens = new ArrayList<>(); // chama o array de listas

    System.out.println("Quantos produtos deseja cadastrar?");
    opcao = sc.nextInt();
    sc.nextLine();

    for (int i = 0; i < opcao; i++) {
      System.out.print("Digite o tipo: ");
      String tipo = sc.nextLine();

      System.out.print("Digite a cor: ");
      String cor = sc.nextLine();

      System.out.print("Digite a quantidade: ");
      int qtde = sc.nextInt();
      sc.nextLine();

      Listas item = new Listas(tipo, cor, qtde);

      item.setTipo(tipo);
      item.setCor(cor);
      item.setQtde(qtde);
      listasitens.add(item);
    }

    System.out.println(" Digie a Opçãoz\n 1 = Adicionar\n 2 = Remover\n 0 = Sair");
    int n = sc.nextInt();

    switch (n) {
      case 0:
        System.out.println("Saindo...");
        break;
      case 1:
        System.out.print("Digite o tipo: ");
      String tipo = sc.nextLine();

      System.out.print("Digite a cor: ");
      String cor = sc.nextLine();

      System.out.print("Digite a quantidade: ");
      int qtde = sc.nextInt();
      sc.nextLine();

      Listas item = new Listas(tipo, cor, qtde);

      item.setTipo(tipo);
      item.setCor(cor);
      item.setQtde(qtde);
      listasitens.add(item);
       
        break;
      case 2:

        break;

      default:
        break;
    }

  }

}