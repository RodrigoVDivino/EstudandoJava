import java.util.Scanner;

public class ControleDeDecisaoSwitchcase {
    public static void main (String [] args){
        Scanner scanner = new Scanner(System.in);



        System.out.println("Entre com o dia da semana: ");
        int diaSemana = scanner.nextInt();


        if (diaSemana ==1){
            System.out.printf("Domingo");
        } else if (diaSemana ==2) {
            System.out.printf("Segunda");
        } else if (diaSemana ==3) {
            System.out.printf("Terça");
        } else if (diaSemana==4) {
            System.out.printf("Quarta");
        } else if (diaSemana==5) {
            System.out.printf("Quita");
        } else if (diaSemana==6) {
            System.out.printf("Sexta");
        } else if (diaSemana==7) {
            System.out.printf("Sábado");
        } else {
            System.out.printf("Não é um dia da semana. ");
        }




        switch (diaSemana){
            case 1 : System.out.printf("Domingo");
             break;
            case 2 : System.out.printf("Segunda-feira");
            break;
            case 3 : System.out.printf("Terça-feira");
            break;
            case 4 : System.out.printf("Quarta-feira");
            break;
            case 5 : System.out.printf("Quinta-feira");
            break;
            case 6 : System.out.printf("Sexta-feira");
            break;
            case 7 : System.out.printf("Sabado");
            break;
            default:
                System.out.printf("Não é um dia da semana válido");
        }
// pra que só a linha desejada seja executada tem q colocar o break; , se nao ele vai executar toda aslinhas de codigo ate achar o break.
        switch (diaSemana){
            case 1 : System.out.printf("Domingo");

            case 2 : System.out.printf("Segunda-feira");

            case 3 : System.out.printf("Terça-feira");

            case 4 : System.out.printf("Quarta-feira");

            case 5 : System.out.printf("Quinta-feira");

            case 6 : System.out.printf("Sexta-feira");

            case 7 : System.out.printf("Sabado");
                break;
            default:
                System.out.printf("Não é um dia da semana válido");
        }


         // se quiser saber se é fim de semana ou dia de semana uma possibilidade de usar o switch
        // no switch pode entar com byte , short, int , char , String ( a partir do java 7) e Enum
        switch (diaSemana){

            case 2 :

            case 3 :

            case 4 :

            case 5 :

            case 6 : System.out.println(" Dia de semana "); break;

            case 1 :

            case 7 : System.out.println(" Fim de semana ");
                break;
            default:
                System.out.printf("Não é um dia da semana válido");
        }

    }
}
