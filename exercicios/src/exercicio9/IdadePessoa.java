package exercicio9;

import java.util.Scanner;

public class IdadePessoa {
    public  static void main (String arg[]) {
        Scanner scanner = new Scanner(System.in);
        int idademes, idadeano, idadedias;

        System.out.printf("Entre com o ano : ");
        idadeano = scanner.nextInt();
        System.out.println("Entre com o mes : ");
        idademes = scanner.nextInt();
        System.out.printf("Entre com o dia : ");
        idadedias = scanner.nextInt();

        System.out.printf("A quantidade de dias é de : " + ((idadeano *360 )+(idademes * 30) + (idadedias)));
    }
}
