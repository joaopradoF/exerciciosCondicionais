package exerciciosCondicionais;

import java.util.Scanner;

public class CaixaEletronico {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		String senha2, cpf2;
		Double valorInicial, valorTirar;
		
		System.out.println("CADASTRO");
		System.out.println("Digite seu CPF");
		final String cpf = ler.next();
		System.out.println("Digite sua senha");
		final String senha = ler.next();
		System.out.println("Deposite um valor na conta: ");
		valorInicial = ler.nextDouble();
		
		System.out.println("LOGIN");
		System.out.println("Digite seu CPF");
		cpf2 = ler.next();
		System.out.println("Digite sua senha");
		senha2 = ler.next();
		
		if (cpf.equals(cpf2) && senha.equals(senha2)) {
			System.out.println("Usuário encontrado! Realizando login...");
			System.out.println("Qual valor você deseja resgatar de " + valorInicial + " ?");
			valorTirar = ler.nextDouble();
			if (valorTirar < valorInicial) {
				System.out.println("OK, realizando transferência");
				System.out.println("Novo saldo: " + (valorInicial - valorTirar));
			} else {
				System.out.println("Saldo indisponível!");
			}
		} else {
			System.out.println("Usuário não encontrado");
		}
		ler.close();
	}
}
