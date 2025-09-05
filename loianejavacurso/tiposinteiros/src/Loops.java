public class Loops {
    // while
    // do-while
    //enquanto alguma condicao for verdadeira
    public static void main(String[] args) {
        int i = 1;  // coount ou cont
        int max = 10;
        System.out.println( " Contando até " +max);
        while (i <=max){
            System.out.println("Valor de i: " +i);
            //avalia a expressao e depois soma +1.
            i++; // i=i +1; ou i +=1;

        }
        System.out.println(i); // tem valor de 11

    // do-while -> esse comando executa o bloco dentro do comando "do" e depois avalia a expressao .
    //O bloco deixa de ser executado após a expressão ficar falsa

        do{
            i++;
            System.out.println("Valor de i: " +i);
        }while (i<15);
        System.out.println(i);
    }

}