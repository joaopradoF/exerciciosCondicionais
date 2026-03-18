package exerciciosCondicionais;

import java.util.Scanner;

public class Par_impar {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double numero;
		
		System.out.println("Informe o número: ");
		numero = ler.nextDouble();
		
		if (numero % 2 == 0) {
			System.out.println("O número é par");
		} else if (numero % 2 == 1) {
			System.out.println("O número é ímpar");
		} else {
			System.out.println("Número inválido");
		}
	ler.close();
	}
}
