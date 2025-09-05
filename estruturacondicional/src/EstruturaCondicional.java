import java.util.Scanner;

public class EstruturaCondicional {
    public static void main ( String [] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Quantas notas deseja adicionar: ");
        int quantidadeNotas = scanner.nextInt();
        // cria um array para armazenar as notas
        double [] notas = new double[quantidadeNotas];

        for ( int i=0; i < quantidadeNotas; i++){
            System.out.println("Digite a nota " + (i+1) + ":");
            notas[i] = scanner.nextDouble();

        }

        //calcula a soma das notas
        double soma = 0;
        for ( double nota : notas){
            soma+= nota;
        }
        double media = soma / quantidadeNotas;
        System.out.println("A média do aluno é de : " +media);
        System.out.println("\n =====proximo exercicio =====");

        System.out.println("Entre com o Ano de nascimento : ");
        int a = scanner.nextInt();
        int idade = java.time.LocalDateTime.now().getYear() - a;


        if (idade<15){
            System.out.println("Não é possivel votar, você tem apenas" + idade + "anos."); }
            else {
            if ((idade >= 16 && idade < 18) || (idade > 70)) {
                System.out.println("Voto opcional , sua idade é de " + idade + "anos.");
            } else {
                System.out.println("Você tem " + idade + " anos, voto obrigatório. ");
            }
        }
        System.out.println("=========== proximo exercicio======");
        System.out.println("Entre com a quantidade de pernas do animal :");
        int qtdPernas = scanner.nextInt();
        System.out.println("Isso é um(a) : ");

        String tipo;
        switch (qtdPernas){
            case 1:
                tipo = "Saci";
                break;
            case 2:
                tipo = "Bípede";
                break;
            case 4:
                tipo = "Quadrúpede";
                break;
            case 6,8:
                tipo = "Aranha";
                break;
            default:
                tipo = "ET";
                break;

       }
        System.out.println(tipo);
    }

    }





