import java.util.Scanner;

/*
 * Exercício 02 - Faça um programa para ler o valor do raio de um círculo, e depois mostrar o valor da área deste círculo com quatro
 * casas decimais conforme exemplos.
 * Fórmula da área: area = pi.raio²
 * Considere o valor de pi = 3.14159
 */
public class Exercicio02 {
	public static void main(String[] args) {
		
		double pi = 3.14159;
		double raio;
		double area;
		
		
		Scanner sc = new Scanner(System.in);
		
		// Entrada de dados
		System.out.println("\n==== Vamos calcular o valor da área de um círculo ====\n");
		
		System.out.print("Informe o valor do raio do círculo: ");
		raio = sc.nextDouble();
		
		// Processamento
		area = pi * Math.pow(raio, 2.00);
		
		// Saída de dados
		System.out.printf("A área do círculo é igual a %.4f", area);
		
		sc.close();
	}
}
