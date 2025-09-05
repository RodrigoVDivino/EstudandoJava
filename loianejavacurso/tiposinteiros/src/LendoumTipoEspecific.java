import java.util.Scanner;

public class LendoumTipoEspecific {
    public static void main(String[] args){
 Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome completo: ");
        String primeiroNome = scanner.nextLine();
        System.out.printf("Digite sua idade: ");
        int idade = scanner.nextInt();
        System.out.println(" Digite sua altura : " );
        double altura = scanner.nextDouble();

        System.out.printf("Seu nome é :" +primeiroNome + "sua idade atual é :" + "e sua altura é de : "+altura);


    }
}
