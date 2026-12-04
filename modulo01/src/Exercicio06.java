import java.util.Scanner;

/*
 * Fazer um programa que leia três valores com ponto flutuante de dupla precisão: A, B, C. Em seguida, calcule e mostre:
 * 
 * a) a área do triângulo retângulo que tem A por base e C por altura.
 * b) a área do círculo de raio C. (pi = 3,14159)
 * c) a área do trapézio que tem A e B por bases e C por altura.
 * d) a área do quadrado que tem lado B.
 * e) a área do retângulo que tem lados A e B.
 */
public class Exercicio06 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		double a, b, c;

		double pi = 3.14159;
		double areaTriangulo;
		double areaCirculo;
		double areaTrapezio;
		double areaQuadrado;
		double areaRetangulo;
		
		// Entrada de dados
		System.out.println("\n=== Vamos calcular a área de algumas formas geometricas ===\n");
		
		System.out.print("Informe o valor de 'a': ");
		a = sc.nextDouble();
		
		System.out.print("Informe o valor de 'b': ");
		b = sc.nextDouble();
		
		System.out.print("Informe o valor de 'c': ");
		c = sc.nextDouble();
		
		// Processamento
		areaTriangulo = (a * c) / 2;
		areaCirculo = pi * Math.pow(c, 2.00);
		areaTrapezio = ((a + b) * c) / 2;
		areaQuadrado = Math.pow(b, 2.00);
		areaRetangulo = a * b;
		
		// Saída de dados
		System.out.printf("\nA área do Triângulo é igual a: %.3f", areaTriangulo);
		System.out.printf("\nA área do Círculo é igual a: %.3f", areaCirculo);
		System.out.printf("\nA área do Trapezio é igual a: %.3f", areaTrapezio);
		System.out.printf("\nA área do Quadrado é igual a: %.3f", areaQuadrado);
		System.out.printf("\nA área do Retângulo é igual a: %.3f", areaRetangulo);
		
		sc.close();
	}
}
