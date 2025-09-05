package exercicio5;

import java.util.Scanner;

public class LitrosCombustivel {
    public static void main ( String []args){
        float cumbustivel;
        double tempogasto;
        int velocidadeMedia;
        Scanner scanner = new Scanner(System.in);
        System.out.println(" Entre com o tempo de viagem : \n");
        tempogasto = scanner.nextDouble();
        System.out.printf(" Entre com a velocidade media da viagem : \n");
        velocidadeMedia = scanner.nextInt();

        var distancia = tempogasto * velocidadeMedia;
        double listros_usados = distancia /12;
        System.out.printf(" A velocidade media da viagem foi de " + velocidadeMedia +"KM/h, \n o tempo gasto na viagem foi de " + tempogasto +" horas,\n e a distancia percorrida "+
                distancia +" km\n,o consumo de combustivel foi de : " + listros_usados +"litros " );



    }
}
