import java.util.Scanner;

public class ex5 {
        public static void main(String[] args) throws Exception {
              Scanner sc = new Scanner(System.in);
              
              double valorHoras,qtdeHoras,salarioBruto, inss,sindicato,fgts,totalDescontos,salarioLiquido,ir;


              System.out.print("Digite a QTDE de Horas Trabalhadas: ");
              qtdeHoras = sc.nextDouble();
              System.out.print("Digite o valor das horas trabalhadas: ");
              valorHoras = sc.nextDouble();

              salarioBruto = qtdeHoras * valorHoras;

              if (salarioBruto  <= 900){
                ir = salarioBruto;

              } else if (salarioBruto <= 1500) {
                 ir = salarioBruto * 0.05;
                
              } else if (salarioBruto <= 2500) {
                 ir = salarioBruto * 0.10;
                
              } else {
                ir = salarioBruto * 0.20;                
              }

              inss = salarioBruto * 0.10;
              sindicato = salarioBruto * 0.03;
              fgts = salarioBruto * 0.11;
              totalDescontos = (inss + sindicato + ir) ;
              salarioLiquido = salarioBruto - totalDescontos;

              System.out.println("QTDE de Horas Trabalhadas: " +  qtdeHoras);
              System.out.println("Valor da hora trabalhada: " + valorHoras);
              System.out.println("Salário Bruto: " +  salarioBruto);
              System.out.println("(-) IR: " +  ir);
              System.out.println("(-) INSS (10%): " +  inss);              
              System.out.println("(-) Sindicato (3%): " +  sindicato);
              System.out.println("FGTS (11%): " +  fgts);
              System.out.println("Total de descontos:  " +  totalDescontos);
              System.out.println("Salário Liquido: " +  salarioLiquido);

                
              sc.close();

        }
    
}
