package uri1010;

import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

        sc.nextInt();
        int quant1 = sc.nextInt();
        double preco1 = sc.nextDouble();

        sc.nextInt();
        int quant2 = sc.nextInt();
        double preco2 = sc.nextDouble();

        double total = (quant1 * preco1) + (quant2 * preco2);

        System.out.printf("VALOR A PAGAR: R$ %.2f%n", total);
		
		sc.close();

	}

}
