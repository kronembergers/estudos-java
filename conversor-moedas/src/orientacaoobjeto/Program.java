package orientacaoobjeto;

import java.util.Locale;
import java.util.Scanner;

import currencyconverter.Converte;
public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		
        
        System.out.print("What is the dollar price? ");
        double dollarPrice = sc.nextDouble();

        System.out.println("How many dollars will be bought? ");
        double amount = sc.nextDouble();

        double result = Converte.dollarToReal(dollarPrice, amount);
        System.out.printf("Amount to be paid in reais = %.2f%n", result);

        sc.close();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		sc.close();
	}

}
