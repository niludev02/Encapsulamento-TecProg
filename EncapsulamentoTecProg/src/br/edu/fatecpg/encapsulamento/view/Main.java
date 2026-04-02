package br.edu.fatecpg.encapsulamento.view;

import br.edu.fatecpg.encapsulamento.model.*;
import java.util.*;

public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int opt;
		do {
			System.out.println("\n=== TRBALHO DE ENCAPSULAMENTO ===");
			System.out.println("1 - Carro" + "\n" + "2 - ContaBancaria" + "\n" + "3 - Produto");
			System.out.print("Opção: ");
			opt = scan.nextInt();

			switch (opt) {
			case 1 -> startProduto();
			case 2 -> startContaBancaria();
			case 3 -> startCarro();
			case 0 -> System.out.print("Saindo...");
			default -> System.out.print("Nao existe essa opcao!");
			}
		} while (opt < 0);
		scan.close();
	}

	static void startProduto() {
		Scanner sc = new Scanner(System.in);
		Carro carro = new Carro();
		int opcao;

		do {
			System.out.println("\n====== MENU CARRO ======");
			System.out.println("1 - Cadastrar carro");
			System.out.println("2 - Exibir dados");
			System.out.println("3 - Calcular custo para encher o tanque");
			System.out.println("0 - Sair");
			System.out.print("Opcao: ");
			opcao = sc.nextInt();
			sc.nextLine();

			switch (opcao) {

			case 1:
				System.out.print("Marca: ");
				carro.setMarca(sc.nextLine());

				System.out.print("Modelo: ");
				carro.setModelo(sc.nextLine());

				System.out.print("Ano: ");
				carro.setAno(sc.nextInt());

				System.out.print("Capacidade do tanque (litros): ");
				carro.setCapacidadeTanque(sc.nextDouble());
				sc.nextLine();

				System.out.println("Carro cadastrado com sucesso!");
				break;

			case 2:
				carro.MostrarDados();
				break;

			case 3:
				System.out.print("Valor da gasolina por litro (R$): ");
				double valor = sc.nextDouble();
				sc.nextLine();

				double total = carro.calcularCustoTanqueCheio(valor);
				System.out.printf("Custo para encher o tanque: R$ %.2f%n", total);
				break;

			case 0:
				System.out.println("Encerrando...");
				break;

			default:
				System.out.println("Opcao invalida!");
			}

		} while (opcao != 0);

		sc.close();
	}

	static void startContaBancaria() {
		Scanner sc = new Scanner(System.in);
		ContaBancaria conta = new ContaBancaria();
		int opcao;

		System.out.print("Nome do titular: ");
		conta.setTitular(sc.nextLine());

		do {
			System.out.println("\n====== MENU BANCO ======");
			System.out.println("1 - Depositar");
			System.out.println("2 - Sacar");
			System.out.println("3 - Exibir dados");
			System.out.println("0 - Sair");
			System.out.print("Opcao: ");
			opcao = sc.nextInt();
			sc.nextLine();

			switch (opcao) {

			case 1:
				System.out.print("Valor a depositar (R$): ");
				double deposito = sc.nextDouble();
				sc.nextLine();
				conta.depositar(deposito);
				break;

			case 2:
				System.out.print("Valor a sacar (R$): ");
				double saque = sc.nextDouble();
				sc.nextLine();
				conta.sacar(saque);
				break;

			case 3:
				conta.MostrarDados();
				break;

			case 0:
				System.out.println("Encerrando...");
				break;

			default:
				System.out.println("Opcao invalida!");
			}

		} while (opcao != 0);

		sc.close();
	}

	static void startCarro() {
		Scanner sc = new Scanner(System.in);
		Produto produto = new Produto();
		int opcao;

		do {
			System.out.println("\n====== MENU PRODUTO ======");
			System.out.println("1 - Cadastrar produto");
			System.out.println("2 - Alterar preco");
			System.out.println("3 - Alterar estoque");
			System.out.println("4 - Exibir dados");
			System.out.println("0 - Sair");
			System.out.print("Opcao: ");
			opcao = sc.nextInt();
			sc.nextLine();

			switch (opcao) {

			case 1:
				System.out.print("Nome do produto: ");
				produto.setNome(sc.nextLine());

				System.out.print("Preco (R$): ");
				produto.setPreco(sc.nextDouble());

				System.out.print("Quantidade em estoque: ");
				produto.setQuantidadeEstoque(sc.nextInt());
				sc.nextLine();

				System.out.println("Produto cadastrado!");
				break;

			case 2:
				System.out.print("Novo preco (R$): ");
				double novoPreco = sc.nextDouble();
				sc.nextLine();
				produto.setPreco(novoPreco);
				break;

			case 3:
				System.out.print("Nova quantidade em estoque: ");
				int novaQtd = sc.nextInt();
				sc.nextLine();
				produto.setQuantidadeEstoque(novaQtd);
				break;

			case 4:
				produto.MostrarDados();
				break;

			case 0:
				System.out.println("Encerrando...");
				break;

			default:
				System.out.println("Opcao invalida!");
			}

		} while (opcao != 0);

		sc.close();
	}
}
