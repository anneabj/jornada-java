/*
 * Exercício 02 - Faça um programa para ler o valor do raio de um círculo, e depois mostrar o valor da área deste círculo com quatro
 * casas decimais conforme exemplos.
 * Fórmula da área: area = pi.raio²
 * Considere o valor de pi = 3.14159
*/

import java.util.Scanner;

public class exercicio02 {
	public static void main(String[] args) {
		
		double raio, pi, area;
		
		pi = 3.14159;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("\n==== Vamos calcular o valor da área de um círculo ====\n");
		
		System.out.print("Informe o valor do raio do círculo: ");
		raio = sc.nextDouble();
		
		area = pi * Math.pow(raio, 2.00);
		
		System.out.printf("A área do círculo é igual a %.4f", area);
		
		sc.close();
	}
}
