import exercicio2.CotacaoDolar;

import java.util.Scanner;

public class Exercicio {
    public static void main (String []args) {

        System.out.println("Entre com a quantidade minima do produto : ");
        Scanner scanner = new Scanner(System.in);
        int qtdMin = scanner.nextInt();
        System.out.println("Entre com a quantidade máxima do produto: ");
        int qtdMax = scanner.nextInt();

        System.out.println(" A média do produto é de : " + (qtdMax - qtdMin) / 2);




        float teste = CotacaoDolar.RetornaDolar(1000, 5.6f );
        System.out.println("A cotacao de R$:" + teste + " reais");


    }}
