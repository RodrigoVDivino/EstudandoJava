public class Formatacaoatalhos {
    /* SEQUENCIA DE ESCAPE           DESCRIÇÃO
        \t                          tab
        \b                          backspace
        \n                          nova linha
        \r                          retorno de carro
        \f                          avanco de pagina
        \`                          aspas simples
        \"                          aspas duplas
        \\                          barra invertida
        \ddd                        constante octal
        \ uxxxx                      costante hexadecimal
     */

    public static void main (String [] args){
        //"Hello, Words"
        System.out.print("\"hello, World!\"\n\r");
        // 1\4
        System.out.println("1\\4");
    }
}
