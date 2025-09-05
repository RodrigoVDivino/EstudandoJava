import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Date date = new Date();
        System.out.print("A hora do sistema é :");
        System.out.println(date.toString());
        System.out.println(date);

        Locale.setDefault(Locale.US);
        Scanner SC = new Scanner(System.in);
        System.out.println(SC);


}}