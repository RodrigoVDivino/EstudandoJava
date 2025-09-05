public class OperadorTernario {
    public static void main (String [] args){
        int n1, n2, r, a, b;
        n1 =4;
        n2 =8;
        // o 'r' recebe 0 se n1 maior que n2, se nao recebe 1
        r = (n1>n2) ? 0:1;
        System.out.printf("O valor de r é " +r );
        System.out.println(" ");
        a = (n1>n2) ? n1:n2;
        System.out.print(a);
        b = (n1>n2)? n1+n2: n1-n2;
        System.out.printf("o valor de b é de :" +b);

        String nome1 = "Rodrigo";
        String nome2 = "Rodrigo";
        String nome3 = new String ("Rodrigo");
        String resultado;
        String segundoresultado;
        String resultadoobjetovalor;
        resultado= (nome1 == nome2) ? "igual" : "diferente";
        // na linha de baixo esta comparado se 2 objetos sao iguais ( nesse caso nao é ja que ele pega o nome rodrigo mas com objeto nome3 e nao o conteudo do objeto ( que seria Rodrigo)
        segundoresultado = (nome1== nome3) ? "igual" : "diferente";
        System.out.printf("o Resultado de nome1 é:" + resultado + ",\n " +"a resposta do segundoresultado é : " +segundoresultado+"\n");

        // na linha de buaxi esta verificando o que esta dentro de nome1 = o que esta dentro de nome3
        resultadoobjetovalor = (nome1.equals(nome3))? "igual" : "diferente ";
        System.out.println(resultadoobjetovalor);



        //

    }
}
