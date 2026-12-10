import java.util.Scanner;

/*
 * Fazer um programa para ler um número inteiro, e depois dizer se este número é negativo ou não.
 */
public class Exercicio01 {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int num;
		
		System.out.print("Digite um número: ");
		num = sc.nextInt();
		
		if (num >= 0) {
			System.out.printf("O número %d é positivo", num);
		}
		
		else {
			System.out.printf("O número %d é negativo", num);
		}
		
		sc.close(); 
	}
}
