import java.util.Scanner;

public class ExercicioAulaAte17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean infoValida = false;
        // boolean notaValida = false;
       /* do {
            System.out.printf("Entre com uma nota maio que 0 e menor que 10 : ");
            int nota = scanner.nextInt();
            if (nota >= 0 && nota <= 10) {
                notaValida = true;
                System.out.println(" Voce digitou a nota :  " + nota);
            } else {
                System.out.println(" Voce digitou uma nota invalida, digite novamente.");
            }
        }

        while (!notaValida);
===================AULA 17 ====== EXERCICIO 2
        do {
            System.out.println("Entre com o nome: ");
            String nomeEntrada = scanner.next();
            System.out.println("Entre com a senha: ");
            String senhaEntrada = scanner.next();
            if (nomeEntrada.equals(senhaEntrada)) {
                System.out.println("Nome igual a senha , digite novamente as informacões");
            } else {
                infoValida = true;
                System.out.println(" Senha e usuários válidos. ");
            }
        } while (!infoValida);


 // =================== AULA 17 ======EXERCICIO 3
        do {
            System.out.println("Entre com o nome: ");
            String nome = scanner.next();
            if (nome.length() > 3) {
                infoValida = true;

            } else {
                System.out.println("Nome com menos de 3 caracteres , digite novamente: ");

            }
        } while (!infoValida);
        infoValida = false;
        do {
            System.out.println("Entre com a idade entre 0 e 150 :");
            int idade = scanner.nextInt();
            if (idade >= 0 && idade <= 150) {
                infoValida = true;
            } else {
                System.out.printf("Entre com a idade novamente: ");
            }
        } while (!infoValida);

        infoValida = false;
        do {

            System.out.println("Entre com o Salário : ");
            double salario = scanner.nextDouble();
            if (salario > 0) {
                infoValida = true;
            } else {
                System.out.println(" Salário menor que 0, digite novamente:");
            }
        } while (!infoValida);
        infoValida = false;
        do {
            System.out.println("Entre com 'f' para feminino e 'm' para masculino. ");
            String sexo = scanner.next();
            if (sexo.toLowerCase().equals("f") || sexo.toLowerCase().equals("m")) {
                infoValida = true;
            } else {
                System.out.println("Entre novamente com a iformacao do sexo correta.");
            }
        } while (!infoValida);

        infoValida = false;
        do {
            System.out.println("Entre com estado civil, 's' para solteiro,'c'para casado,'v' para viuvo e 'd' para divorsiado.");
            String estadoCivil = scanner.next();
            if (estadoCivil.toLowerCase().equals("s") || estadoCivil.toLowerCase().equals("c") || estadoCivil.toLowerCase().equals("v") || estadoCivil.toLowerCase().equals("d")) {
                infoValida = true;
                System.out.printf("Dados corretos.");
            } else {
                System.out.println("Entre com os dados corretos para estado civil: ");
            }
        } while (!infoValida);
//==============  AULA 17 EXERCICIO 4===

        int paisA = 80000;
        int paisB = 200000;
        int count = 0;

        while (paisA < paisB) {
            paisA += (paisA / 100) * 3;
            paisB += (paisB / 100) * 1.5;
            count++;
        }
        System.out.println("populacao A"+paisA);
        System.out.println("populacao B"+paisB);
        System.out.println(count);
    }

//========AULA17 EXERCICIO 5
        do {
            System.out.printf("Entre com a População da  primeira cidade: ");
            int cidadeA = scanner.nextInt();
            if (cidadeA > 0) {
                infoValida = true;
            } else {
                System.out.printf("Digite novamente uma quantidade de populacao positiva.");
            }
        } while (!infoValida);
        do {
            System.out.printf("Entre com a população da segunda cidade: ");
            int cidadeB = scanner.nextInt();
            if (cidadeB > 0) {
                infoValida = true;
            } else {
                System.out.printf("Digite novamente uma quantidade de população positiva.");
            }
        } while (!infoValida);
        do {
            System.out.printf("Entre com  a taxa de crescimento A");
            int taxA = scanner.nextInt();

            if () {
                infoValida = true;
                taxA = String.valueOf(scanner.hasNextInt());
            } else {
                System.out.printf("Não é um inteiro m digite novamente um numero valido.");
            }
        } while (!infoValida);

        System.out.printf("Entre com a taxa de crescimento da cidade B");
        double taxB = scanner.nextDouble();


 =======AULA 15 EXERCICIO 3=============

        System.out.printf("Entre com 'f' para feminino e 'm' para masculino. ");
        String nameEnter = scanner.next().toLowerCase();
        if (!nameEnter.equals("f") && !nameEnter.equals("m")) {
            System.out.println("SEXO INVALIDO");
        }
        if (nameEnter.equals("f")) {

            System.out.println(" SEXO FEMININO " + nameEnter);

        }
        if (nameEnter.equals("m")) {

            System.out.println("SEXO MASCULINO " + nameEnter);
        }

*/

        System.out.println("Entre com uma Letra : ");
        String letraEnter = scanner.next().toLowerCase();


        if ((letraEnter.equals("a")) || (letraEnter.equals("e")) || (letraEnter.equals("i")) || (letraEnter.equals("o")) || (letraEnter.equals("u"))) {
            System.out.println(" A letra é vogal !!!!: " + letraEnter);
        } else {
            System.out.println("É CONSOANTE OU NUMERO");
        }


//A============AULA 15 EXERCICIO 5====
        System.out.println("Entre com a primeira nota: ");
        int gradeFist = scanner.nextInt();
        System.out.println("Entre com a segunda nota :");
        int gradeSecond = scanner.nextInt();

        double media = (gradeFist + gradeSecond) / 2;
        if (media == 10) {
            System.out.println("Aprovado com distinção. Sua média é de : " + media);

        }
        if (media > 7) {
            System.out.println("APROVADO - Sua média é de : " + media);
        } else {
            System.out.println("Reprovado. Sua média é de : " + media);
        }

        int[] arrayMaiior = new int[3];

        System.out.println("Entre com o primeiro numero ");
        int fistNumber = scanner.nextInt();
        System.out.println("Entre com o segundo numero ");
        int secondNumber = scanner.nextInt();
        System.out.println("Entre com o terceiro numero ");
        int thirdNumber = scanner.nextInt();

        if (fistNumber > secondNumber && fistNumber > secondNumber && secondNumber > thirdNumber) {
            System.out.println("A ordem é :" + fistNumber + secondNumber + thirdNumber);
        }
        if (fistNumber > secondNumber && fistNumber > thirdNumber && thirdNumber > secondNumber) {
            System.out.println("A ordem é :" + fistNumber + thirdNumber + secondNumber);
        }
        if (secondNumber > fistNumber && secondNumber > thirdNumber && fistNumber > thirdNumber) {
            System.out.println("A ordem é " + secondNumber + fistNumber + thirdNumber);
        }
        if (secondNumber > thirdNumber && secondNumber > fistNumber && thirdNumber > fistNumber) {
            System.out.println("A ordem é : " + secondNumber + thirdNumber + fistNumber);
        }
        if (thirdNumber > fistNumber && thirdNumber > secondNumber && fistNumber > secondNumber) {
            System.out.println("A ordem é " + thirdNumber + fistNumber + secondNumber);
        }
        if (thirdNumber > fistNumber && thirdNumber > secondNumber && secondNumber > fistNumber) {
            System.out.println("A ordem é " + thirdNumber + secondNumber + fistNumber);
        }
    }
}







