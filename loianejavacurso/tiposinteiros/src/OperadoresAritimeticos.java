public class OperadoresAritimeticos {
    public static void main (String []args){
        int resultado = 1+2;
        System.out.println(resultado);

         resultado = resultado-1;
        System.out.println(resultado);

        resultado = resultado*2;
        System.out.println(resultado);

        resultado = resultado/2;
        System.out.println(resultado);

        resultado = resultado+8;
        System.out.println(resultado);

        resultado = resultado%7;
        System.out.println(resultado);

        String primeiroNome = "Esta é";
        String segundoNome = " uma String concatenada. \n ";
        String terceiroNome = primeiroNome+segundoNome;
        System.out.print(terceiroNome);

        System.out.println(resultado++);  //as 3 proximas linhas sao a mesma coisa.
        //resultado++; //4
        //resultado = resultado+1;
        //resultado+= 1 ;
        System.out.println(resultado);
    }
}
