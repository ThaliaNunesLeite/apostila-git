import java.util.Scanner;
public class ex6 {

     public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int semana =0;
         
        
        System.out.println("Digite o dia da semana de 1 a 7");       
        semana = sc.nextInt();             
         
        switch (semana) {    
               
            case 1:
            System.out.println("Segunda");
                
                break;

            case 2:
             System.out.println("Terça");
                
                break;

            case 3:
             System.out.println("Quarta");
                
                break;

            case 4:
             System.out.println("Quinta");
                
                break;

            case 5:
            System.out.println("Sexta");
                
                break;
            case 6:
            System.out.println("Sábado");
                
                break;
                case 7:
            System.out.println("Domingo");
                
                break;
                        
            default:
             System.out.println("Valor Inválido");
                break;
        }
         sc.close();
    }
}    


         

     
    

