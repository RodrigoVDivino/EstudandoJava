package exercicio10;

import java.util.Scanner;

public class RelacionamentoOrdem {
    public static void main (String [] args){
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Entre com o primeiro numero :");
        int primeironumero = scanner.nextInt();
        System.out.println("Entre com o segundo nunero : ");
        int segundonumero = scanner.nextInt();

        if ( primeironumero == segundonumero){
            System.out.printf(" Numeros são iguais. ");
        } if (primeironumero >segundonumero){
            System.out.printf(" \n O primeiro numero é maior que o segundo numero " );
        } else {
            System.out.printf("\n O primeiro numero é menor que o segundo numero ");
        }if ( primeironumero >= segundonumero){
            System.out.printf("\n O primeiro numero é maior ou igual ao segundo numero ");
        } else{
            System.out.printf("\n O proimeiro numero é menor  ou igual que o segundo numero ");
        }
    }
}
