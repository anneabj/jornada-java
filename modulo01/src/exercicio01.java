import java.util.Scanner;

/*
 * Exercício 01 - Faça um programa para ler dois valores inteiros, e depois mostrar na tela
 * a soma desses números com uma mensagem explicativa, conforme exemplos.
*/

public class exercicio01 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int x, y, soma;
		
		System.out.println("=== Vamos Somar ===");
		
		System.out.print("Digite o 1° número: ");
		x = sc.nextInt();
		
		System.out.print("Digite o 2° número: ");
		y = sc.nextInt();
		soma = x + y;
		
		System.out.printf("\nA soma de %d + %d é igual a %d.", x, y, soma);
		
		sc.close();
	}
}
