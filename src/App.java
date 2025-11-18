import java.util.Scanner;

public class App {
    static String cpf;
    static int d1, d2, d3, d4, d5, d6, d7, d8, d9, d10 = 0, d11 = 0, calculo, resto;
    static int calculo2, resto2;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu CPF:");
        cpf = sc.nextLine();

        if (cpf.length() != 11) {
            System.out.println("CPF inválido, deve ter 11 dígitos.");
            return;
        }

        if (cpf.equals("00000000000") || cpf.equals("11111111111") || cpf.equals("22222222222") ||
                cpf.equals("33333333333") || cpf.equals("44444444444") || cpf.equals("55555555555") ||
                cpf.equals("66666666666") || cpf.equals("77777777777") || cpf.equals("88888888888") ||
                cpf.equals("99999999999")) {
            System.out.println("CPF inválido, você digitou uma sequência repetida.");
            return;
        }

        d1 = cpf.charAt(0) - 48;
        d2 = cpf.charAt(1) - 48;
        d3 = cpf.charAt(2) - 48;
        d4 = cpf.charAt(3) - 48;
        d5 = cpf.charAt(4) - 48;
        d6 = cpf.charAt(5) - 48;
        d7 = cpf.charAt(6) - 48;
        d8 = cpf.charAt(7) - 48;
        d9 = cpf.charAt(8) - 48;

        calculoPrimeiraValidacao();
        calculoSegundaValidacao();

        if (d10 == (cpf.charAt(9) - 48) && d11 == (cpf.charAt(10) - 48)) {
            System.out.println("CPF válido");
        } else {
            System.out.println("CPF inválido");
        }
        sc.close();
    }

    static void calculoPrimeiraValidacao() {
        calculo = d1 * 10 + d2 * 9 + d3 * 8 + d4 * 7 + d5 * 6 + d6 * 5 + d7 * 4 + d8 * 3 + d9 * 2;
        resto = calculo % 11;
        if (resto < 2) {
            d10 = 0;
        } else {
            d10 = 11 - resto;
        }

    }

    static void calculoSegundaValidacao() {

        calculo2 = d1 * 11 + d2 * 10 + d3 * 9 + d4 * 8 + d5 * 7 + d6 * 6 + d7 * 5 + d8 * 4 + d9 * 3 + d10 * 2;
        resto2 = calculo2 % 11;
        if (resto2 < 2) {
            d11 = 0;
        } else {
            d11 = 11 - resto2;
        }

    }


}