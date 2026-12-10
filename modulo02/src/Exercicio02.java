import java.util.Scanner;

/*
 * Fazer um programa para ler um número inteiro e dizer se este número é par ou ímpar.
 */
public class Exercicio02 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int num, resto;
		
		System.out.print("Digite um número: ");
		num = sc.nextInt();
		
		resto = num % 2;
		
		if (resto == 0) {
			System.out.printf("O número %d é par", num);
		}
		else {
			System.out.printf("O número %d é ímpar", num);
		}
		
		sc.close();
	}
}
