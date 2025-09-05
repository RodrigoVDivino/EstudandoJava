import java.util.Scanner;

public class Condicional {
    public static void main ( String []args){
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Entre com a idade: ");
        int idade = scanner.nextInt();

        if (idade >=18){
            System.out.printf(" É MAIOR DE IDADE ");
        } else {
            System.out.printf(" NÃO É MAIOR DE IDADE ");
        }

        // preco barato <=10
        // 10 <valor< 15- desconto
        // 15<= valor 17 pesquisar mais
        // >=17 muito caro

        System.out.printf("Entre com o valor : ");
        double valor = scanner.nextDouble();
        if ( valor <=10) {
            System.out.printf(" preco barato ");
        }
           else if  ( valor >10 && valor <15){
                System.out.printf(" pedir desconto ");
            } else if (valor >=15 && valor <17){
                System.out.printf(" pesquisar mais");
            } else{
                System.out.printf(" Valor muito caro");
            }
        }
    }

