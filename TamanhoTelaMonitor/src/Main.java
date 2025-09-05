import java.awt.*;
import java.util.Arrays;
import java.util.Locale;

public class Main {
    public static  void main (String [] args){

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        double width = screenSize.getWidth();
        double heith = screenSize.getWidth();

        System.out.println("O tamanho da tela é de " +width +"largura" + "e" + heith + "altura");
    }
}
