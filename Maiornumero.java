package exerciciosCondicionais;

import java.util.Scanner;

public class Maiornumero {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double numero1, numero2, numero3;
		
		System.out.println("Digite o primeiro número: ");
		numero1 = ler.nextDouble();
		System.out.println("Digite o segundo número: ");
		numero2 = ler.nextDouble();
		System.out.println("Digite o terceiro número: ");
		numero3 = ler.nextDouble();

		if (numero1 > numero2 && numero1 > numero3) {
			System.out.println(numero1 + " é o maior número");
		} else if (numero2 > numero1 && numero2 > numero3) {
			System.out.println(numero2 + " é o maior número");
		} else {
			System.out.println(numero3 + " é o maior número");
		}
		ler.close();
	}

}
