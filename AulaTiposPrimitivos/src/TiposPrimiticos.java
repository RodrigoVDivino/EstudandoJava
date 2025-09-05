import java.util.Scanner;

public class TiposPrimiticos {
    public  static void main (String [] args){
    float nota = 9.7f;
        System.out.print(nota);
    int numero = 6;
        System.out.print(numero);
        Scanner teclado = new Scanner (System.in);
        String nome = "Rodrigo";
        System.out.printf("A nota de " + nome + "é de " + nota+ ".");
        System.out.println(" ");
        System.out.printf(" Entre com o nome do aluno :");
        String name = teclado.nextLine();
        System.out.printf("Digite a nota do aluno :");
        float  number = teclado.nextFloat();

        System.out.printf("A nota de %s é %1f \n" , name, number);

}}
