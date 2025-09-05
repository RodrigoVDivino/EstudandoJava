package exercicio12;

import java.util.Scanner;

public class Modulodex {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Módulo de numero \n\n");
        System.out.printf("Entre com o numero inteiro: ");
        int numero = scanner.nextInt();

        int moduloNumero = (numero<0)? moduloNumero = numero*(-1) : numero;
        System.out.println("O modulo do numero é : "+moduloNumero);
    }
}
