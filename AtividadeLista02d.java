package Lista02;

import java.util.Locale;
import java.util.Scanner;

public class AtividadeLista02d {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.ENGLISH);

        int quantidadePessoas;
        double preco1,preco2,preco3;

        System.out.println("Informe o preço da viagem para a Alemanha:");
        preco1= scanner.nextDouble();

        System.out.println("Informe o preço da viagem para Portugal:");
        preco2 = scanner.nextDouble();

        System.out.println("Informe o preço da viagem para a Itália:");
        preco3= scanner.nextDouble();

        System.out.println("Informe a quantidade de pessoas que irão na viagem:");
        quantidadePessoas= scanner.nextInt();

        System.out.println("O valor total da viagem foi de : " + ((preco1+preco2+preco3)*quantidadePessoas));



        scanner.close();
    }
}
