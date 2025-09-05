package exercicio13;

import java.util.Arrays;
import java.util.Scanner;

public class OrdemCrescente {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Entre com a quantidade de numeros que deseja fazer a forma decrescente: " );
        int Quantidade = scanner.nextInt(); //Este valor é igual a quantidade de números para adicionar ao array.
        int[] Numeros = new int[Quantidade]; //Inicia os valores com a mesma quantidade de valores da variável "Quantidade"

        System.out.print("Ordenador de números\n\n");

        for (int x = 0; x < Quantidade; x++) {
            System.out.print("Digite o " + (x + 1) + " número:  ");
            Numeros[x] = scanner.nextInt();
        }

        Arrays.sort(Numeros); //Usando o método de arrays para organizar automaticamente os arrays para mim

        System.out.println("\n\nOs números em ordem crescente são:");
        for (int Numero : Numeros) {
            System.out.println(Numero);
        }
    }
}