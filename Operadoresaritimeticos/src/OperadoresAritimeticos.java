public class OperadoresAritimeticos {

    public  static void  main( String [] args){

        int n1 = 5;
        int n2 = 10;
        float m = (n1 + n2)/2;
        System.out.println("A média é igual a: "+m);

        int numero =5;
        numero++;
        System.out.println(numero);

        int  num2 = 5;
        int  valor = 5 + num2++;
        // o num2 vai ter valor de 5, mas nesse caso ele faz a operacao da soma e joga o resultado em valor ,
        // e só depois incrementa o num2 que fica valendo 6.
        System.out.println(valor);
        System.out.println("o valor de num2 depois da aperacao de soma é: " +num2);

        int x = 4;
        x +=2;  // x = x +2;
        // nesse caso x tem valor de 4, e recebe x+=2 ( que e a mesma coisa de x+ 2) entao resultado fica 6
        System.out.println(x);

        int ndiv = 10;
        int divisordiv = 5;
        float div = ndiv / divisordiv;
        System.out.println("O resultado da divisão é : " + div);


        float v = 8.9f;
        int ar =(int) Math.floor(v);
        System.out.println("o resultado do Math.floor é de :" +ar);
        int ar1 = (int) Math.round(v);
        System.out.println("O resultado do Math.round é de " +ar1);
        double aleatorio = Math.random();
        System.out.println("O numerp aleatório é de :" +aleatorio);
        // para ter um intervalo maior uma possivilidade é  x + Math.Random() * ( numeromaximo - x)

        int numeromaximo = 10;
        int xaleatorio = 1;
         double alemath = Math.random();
        int numerointervalo =  (int)(xaleatorio+ alemath * (numeromaximo - xaleatorio));
        System.out.println("o Numero escolho  do intervalo entre" + xaleatorio + "e" + xaleatorio + "é :" + numerointervalo );






    }
}
