import java.util.Scanner;
public class ex9 {
    public static void main(String[] args) throws Exception { 
        Scanner sc = new Scanner(System.in);
        int contador = 0;
            
System.out.println( "Telefonou para a vítima?");
int r1 = sc.nextInt();
System.out.println("Esteve no local do crime?");
int r2 = sc.nextInt();
System.out.println("Mora perto da vítima?");
int r3 = sc.nextInt();
System.out.println("Devia para a vítima?");
int r4 = sc.nextInt();
System.out.println("Já trabalhou com a vítima?");
int r5 = sc.nextInt();

 if (r1 == 1){
    contador++;
 }if (r2 == 1){
    contador++;
 }if (r3 == 1){
    contador++;
 }if (r4 == 1){
    contador++;
 } if (r5 == 1){
    contador++;
 } 
 System.out.println(contador) ;

 if( contador == 2) {
  System.out.println("Suspeita");
 } else if (contador >= 3 && contador <=4){
    System.out.println("Cumplice");

 } else if (contador >=5) {
    System.out.println("Assasino");    
    
 } else {
    System.out.println("Inocente");
 }
  
   
   sc.close();
    }
}
