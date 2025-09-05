public class LoopFor {
    public static void main (String [] args) {
        // executa um block de código que está dentro do comando for enquant ouma expressão
        // for verdadeira
        //Muiiiiito utilizado na programação.
        //for ( inicializacao ; condicão; atualizacao){
        //}


        for (int i =0; i<5;i++){
            System.out.println("i tem valor : "+i);
        }

        for (int i=5; i>0; i--){
            System.out.println("ï tem valor de : "+i);
        }

        // for com mais de uma variavel
        for ( int i=0, j=10; i<j;i++,j--){
            System.out.println("i tem valor de : " +i+ "e j tem valor :"+j);

        }
        int count= 0;
        for (;count <5;){
            System.out.println(" valor de count "+count);
            count +=2;
        }
        for (int cont=0; cont<10; cont +=2 ){
            System.out.println("o valor de cont é " +cont);
        }

        int soma =0;
        for(int i=1; i < 5; soma += i++);
            System.out.println("O valor da soma é : " + soma);

    }
}
