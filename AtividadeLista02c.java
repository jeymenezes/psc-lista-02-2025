package Lista02;

import java.util.Locale;
import java.util.Scanner;

public class AtividadeLista02c {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.ENGLISH);

        double a,b,c,d;

        System.out.println("Digite a primeira nota: ");
        a = scanner.nextDouble();

        System.out.println("Digite a segunda nota: ");
        b= scanner.nextDouble();

        System.out.println("Digite a terceira nota: ");
        c= scanner.nextDouble();

        System.out.println("Digite a quarta nota: ");
        d= scanner.nextDouble();

        System.out.println("A média das notas foi: " + ((a+b+c+d)/4));


        scanner.close();
    }
}
