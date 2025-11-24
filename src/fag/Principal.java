package fag;

import java.util.Scanner;

import fag.objetos.Conta;

public class Principal {
	public static Scanner scan = new Scanner(System.in);
	public static Conta conta = new Conta();

	public static void main(String[] args) {
		menu();

	}

	public static void menu() {
		int escolha = 0;

		do {
			System.out.println("  MENU  ");
			System.out.println("1 -- Depositar.");
			System.out.println("2 -- Sacar.");
			System.out.println("3 -- Saldo na conta.");
			System.out.println("0 -- Sair");

			validarEscolha(escolha);

		} while (escolha != 0);
	}

	public static void validarEscolha(int escolha) {
		escolha = scan.nextInt();
		scan.nextLine();
		switch (escolha) {
		case 1:
			depositar();
			break;
		case 2:
			sacar();
			break;
		case 3:
			meuSaldo();
			System.out.printf("Seu saldo: %.2f.\n\n", conta.getSaldo());
			menu();
			break;
		case 0:
			System.out.println("Obrigado por utlizar o sistema !");
			break;
		default:
			System.out.println("Informe uma opcao valida !");
			menu();
			break;
		}

	}

	public static void meuSaldo() {
		System.out.printf("Seu saldo: %.2f.\n\n", conta.getSaldo());
		menu();
	}

	public static void sacar() {
		System.out.printf("Seu saldo: %.2f", conta.getSaldo());
		System.out.println("");
		double valor = scan.nextDouble();
		if (valor > conta.getSaldo() || valor < 0) {
			System.out.println("Valor invalido ou insuficiente.");
			System.out.println("Informe um valor valido.");
			sacar();
		} else {
			System.out.println("Informe o valor do saque:");
			conta.setSaldo(scan.nextDouble());
			System.out.printf("Saque feito com sucesso!\n\n");
			
			menu();

		}
	}

	public static void depositar() {
		System.out.printf("Seu saldo: %.2f\n", conta.getSaldo());

		System.out.printf("Deposite o valor desejado:");

		conta.setSaldo(scan.nextDouble());
		System.out.println("Valor depositado com sucesso !\n\n");
		
		menu();
	}

}
