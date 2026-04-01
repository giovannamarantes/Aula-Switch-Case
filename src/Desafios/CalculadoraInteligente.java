package Desafios;
import java.util.Scanner;

public class CalculadoraInteligente {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Entrada dos valores
		System.out.print("Digite o primeiro número: ");
		double num1 = sc.nextDouble();

		System.out.print("Digite o segundo número: ");
		double num2 = sc.nextDouble();

		// Menu de operações
		System.out.println("\nEscolha a operação:");
		System.out.println("1 - Soma (+)");
		System.out.println("2 - Subtração (-)");
		System.out.println("3 - Multiplicação (*)");
		System.out.println("4 - Divisão (/)");

		int opcao = sc.nextInt();

		double resultado;

		// Switch case
		switch (opcao) {
		case 1:
			resultado = num1 + num2;
			System.out.println("Resultado: " + resultado);
			break;

		case 2:
			resultado = num1 - num2;
			System.out.println("Resultado: " + resultado);
			break;

		case 3:
			resultado = num1 * num2;
			System.out.println("Resultado: " + resultado);
			break;

		case 4:
			if (num2 != 0) {
				resultado = num1 / num2;
				System.out.println("Resultado: " + resultado);
			} else {
				System.out.println("Erro: divisão por zero");
			}
			break;

		default:
			System.out.println("Opção inválida");
		}

		sc.close();
	}
}
