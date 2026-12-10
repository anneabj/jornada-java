import java.util.Scanner;
/*
 * Leia 2 valores inteiros (A e B). Após, o programa deve mostrar uma mensagem "São Múltiplos" ou "Não são Múltiplos", indicando se os valores lidos são múltiplos entre si.
 * Atenção: os números devem poder ser digitados em ordem crescente ou decrescente.
 */
public class Exercicio03 {
	
	public static void main(String[] args) {
		
		int a, b;
		int restoA, restoB;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite o valor de A: ");
		a = sc.nextInt();
		
		System.out.print("Digite o valor de B: ");
		b = sc.nextInt();
		
		restoA = a % b;
		restoB = b % a;
		
		if (restoA == 0 || restoB == 0) {
			System.out.println("São Múltiplos");
		}
		else {
			System.out.println("Não são Múltiplos");
		}
		
		sc.close();
	}
}
