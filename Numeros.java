package exerciciosCondicionais;

import java.util.Scanner;

public class Numeros {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Double numero;
		
		System.out.println("Digite o número");
		numero = ler.nextDouble();
		
		if (numero > 0) {
			System.out.println(numero + " é positivo");
		} else if (numero < 0) {
			System.out.println(numero + " é negativo");
		} else {
			System.out.println("O número é zero");
		}
		ler.close();
	}

}
