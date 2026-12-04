import java.util.Scanner;

/*
 * Exercício 03 - Fazer um programa para ler quatro valores inteiros A, B, C e D. 
 * A seguir, calcule e mostre a diferença do produto de A e B pelo produto de C e D 
 * segundo a fórmula: DIFERENCA = (A * B - C * D).
 */
public class Exercicio03 {
	public static void main(String[] args) {
		
		int a, b, c, d, diferenca;
		
		Scanner sc = new Scanner(System.in);
		
		// Entrada de dados
		System.out.println("\n=== Vamos calcular a diferença do produto 'a' e 'b' pelo produto de 'c' e 'd' ===\n");
		
		System.out.print("Digite o valor de 'a': ");
		a = sc.nextInt();
		
		System.out.print("Digite o valor de 'b': ");
		b = sc.nextInt();
		
		System.out.print("Digite o valor de 'c': ");
		c = sc.nextInt();
		
		System.out.print("Digite o valor de 'd': ");
		d = sc.nextInt();
		
		// Processamento
		diferenca = a * b - c * d;
		
		// Saída de dados
		System.out.print("\n A diferença do produto de 'a' e 'b' pelo produto de 'c' e 'd' é igual a: " + diferenca);
		
		sc.close();
	}
}
