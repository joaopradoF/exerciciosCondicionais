package exerciciosCondicionais;

import java.util.Scanner;

public class Triangulo {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		double medicao1, medicao2, medicao3;
		
		System.out.println("Digite a medição do primeiro lado: ");
		medicao1 = ler.nextDouble();
		System.out.println("Digite a medição do segundo lado: ");
		medicao2 = ler.nextDouble();
		System.out.println("Digite a medição do terceiro lado: ");
		medicao3 = ler.nextDouble();
		
		if (medicao1 == medicao2 && medicao3 == medicao2) {
			System.out.println("Triângulo equilátero");
		} else if (medicao1 == medicao2 || medicao1 == medicao3 || medicao2 == medicao3) {
			System.out.println("Triângulo isósceles");
		} else {
			System.out.println("Triângulo escaleno");
		}
		ler.close();
	}
}
