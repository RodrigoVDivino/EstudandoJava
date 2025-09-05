package exercicio6;

import java.util.Scanner;

public class Temperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String opcaoTemperatura;
        double temperatura;
        System.out.printf("Entre com a temperatura desejada :");
        temperatura = scanner.nextDouble();
        System.out.printf(" Se deseja conversao de Celsius para Fahrenheit digite 'f', se prefere a conversao Fahrenheit para Celsius digite 'c': ");
        opcaoTemperatura = scanner.next().toLowerCase();

        if (!opcaoTemperatura.equals("f") && !opcaoTemperatura.equals("c")) {
            System.out.printf(" Digitou a opcao errada .");}

             if ("f".equals(opcaoTemperatura)) {

                System.out.printf(" A temperatura em Fahrenheiet é de : " + (9 * temperatura + 160) / 5 + "graus. ");

            }  if ("c".equals(opcaoTemperatura)){

                System.out.printf(" A temperatura em Celsius é de: " + (temperatura - 32) * 5 / 9 + "graus. ");
            }


        }

}
