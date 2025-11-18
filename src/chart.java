import java.util.Scanner;
public class chart {
    public static void main (String [] args) {
        Scanner teclado = new Scanner(System.in);

        String data;
        String mesExtenso = "";

        System.out.print("Digite uma data no formato dd/mm/aaaa: ");
        data = teclado.nextLine();

        String mes = "" + data.charAt(3) + data.charAt(4);
        
        switch (mes) {
            // exemplo de cases com estrutura mais compacta
            case "01": mesExtenso = "janeiro"; break;
            case "02": mesExtenso = "fevereiro"; break;
            case "03": mesExtenso = "março"; break;
            case "04": mesExtenso = "abril"; break;
            case "05": mesExtenso = "maio"; break;
            case "06": mesExtenso = "junho"; break;
            case "07": mesExtenso = "julho"; break;
            case "08": mesExtenso = "agosto"; break;            
            case "09": mesExtenso = "setembro"; break;
            case "10":
                mesExtenso = "outubro";
                break;
            case "11":
                mesExtenso = "novembro";
                break;
            case "12":
                mesExtenso = "dezembro";
                break;
            default:
                mesExtenso = "mês inválido";
                break;
        }

        System.out.println(mes +  mesExtenso);

        
        teclado.close();
    }
}

    