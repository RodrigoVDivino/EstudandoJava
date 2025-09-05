package exercicio3;

import java.util.Scanner;

public class PagComissaoVendedor  {

    public static void main (String [] args) {

        String idVendedor;
        String codigoDaPeca;
        float precoDapeca;
        int quantodadeVendida;

        Scanner scanner = new Scanner(System.in);
        System.out.printf(" Entre com o ID do vendedor : ");
         idVendedor = scanner.nextLine();
        System.out.printf(" Entre com o codigo da Peça : ");
        codigoDaPeca = scanner.nextLine();
        System.out.printf(" Entre com o preco da peça : ");
        precoDapeca = Float.parseFloat(scanner.nextLine());
        System.out.printf(" Entre com a quantidade Vendida : ");
        quantodadeVendida = scanner.nextInt();
         float valortotalvenda = (precoDapeca * quantodadeVendida);
        float comissaopeca = (precoDapeca * quantodadeVendida) *0.05f;

        System.out.printf(" O vendedor " + idVendedor +" vendeu " + quantodadeVendida + " de " +codigoDaPeca + " ao preço de " + precoDapeca + " por unidade, tendo como resultado de comissao de venda : " + comissaopeca+ " e total de venda " + valortotalvenda );



    }

}
