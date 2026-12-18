package application;

import java.util.Locale;
import java.util.Scanner;

import entity.entity;

public class application {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.printf("Enter accout number:");
		int conta = sc.nextInt();
		sc.nextLine();
		System.out.printf("Enter accout holder:");
		String nome = sc.nextLine();
		System.out.printf("Is there na initial deposit (y/n)?");
		char resp = sc.next().charAt(0);
		entity minhaconta;
		if (resp == 'y') {
			System.out.print("Enter initial deposit value: ");
			double depositoInicial = sc.nextDouble();
			minhaconta = new entity(conta, nome, depositoInicial);
		} else {
			minhaconta = new entity(conta, nome);
		}

		System.out.println();
		System.out.println("Account data:");
		System.out.println(minhaconta);

		System.out.println();
		System.out.print("Enter a deposit value: ");
		minhaconta.deposito(sc.nextDouble());
		System.out.println("Updated account data:");
		System.out.println(minhaconta);

		System.out.println();
		System.out.print("Enter a withdraw value: ");
		minhaconta.saque(sc.nextDouble());
		System.out.println("Updated account data:");
		System.out.println(minhaconta);

		sc.close();

		sc.close();
	}

}
