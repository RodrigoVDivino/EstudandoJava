package exercicio7;

import java.util.Scanner;

public class VolumeLataOleo {
    public static void main (String []args) {
        int raio, altura ;
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Entre com o valor do Raio:  ");
        raio = scanner.nextInt();
        System.out.printf("Entre com o valor da altura : ");
        altura= scanner.nextInt();

        System.out.printf("o Valor do volume é de :" + 3.14159 * raio * raio *altura  );

    }

}
