import java.util.Scanner;

public class EstruturaCondicionalSimples {
    public  static void main (String [] args) {
     /* inicio 
     leia <-(n1+n2)/2
     escreva (m)
     se (m >9) entao
     Escreva (parabens)
     fim se
     fimlgoritimo
     */
        Scanner teclado = new Scanner(System.in);
        System.out.println("Entre com o primeiro numero: ");
        float n1 = teclado.nextFloat();
        System.out.println("Entre com o segundo numero: ");
        float n2= teclado.nextFloat();
        double media = (n1 +n2) /2;
        if (media >9){
            System.out.println("Parabens ! sua média é de :" +media);
        } else {
            System.out.println("continue se esforçando!, sua média é de :" +media );
        }
      


    }
    }

