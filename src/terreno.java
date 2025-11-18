import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class terreno {
    public static void main(String[] args) throws Exception {
       Scanner sc = new Scanner(System.in);
	   int frente = 0, lateral = 0;
	   double mtsQuadrado = 0, valorTerreno, areaTotal= 0,valorTotal = 0;
	   
	   double valor = 0;
	  
	  try {
	      
	  
	    System.out.println(" Digite a dimensão da frente do terreno");
	    frente = sc.nextInt();  
	    
	    System.out.println(" Digite a dimensão da lateral do terreno");
	    lateral = sc.nextInt();
	    
	    System.out.println(" Digite o metro quadrado do terreno");
	    mtsQuadrado = sc.nextFloat();
	    
	    System.out.println(" Digite o valor do terreno");
	    valorTerreno = sc.nextFloat();
	    
	    
	  } catch(InputMismatchException e) {
        System.out.println("Erro: O programa só aceita números");
        
	  } catch(NoSuchElementException e) {
        System.out.println("Erro: Tentou acessar algo que não existe mais.");
        
	  } catch(IllegalStateException e) {
        System.out.println("Erro: o programa tentou usar algo na hora errada.");
        
	  } catch(Exception e) {
            System.out.println("Error, tente de novo.");
        
	  } 
	      
	   areaTotal = (frente * lateral);
	   valorTotal = (mtsQuadrado * areaTotal);
	 
	  
	  if (frente == lateral) {
	      
	      valor = (valorTotal * 1.10);
	      System.out.println("O terreno é quadrado perfeito, então tem um aumento de 10%");
	      
	  } else {
	      
	     valor = (valorTotal * 0.98);
	     System.out.println("O terreno não é um quadrado perfeito, então tem um desconto de 2%");
	      
	  }
	  
	  System.out.printf("O valor do terreno é: R$ %.2f reais", valor);
        sc.close(); 
	    
	    
	}
}
