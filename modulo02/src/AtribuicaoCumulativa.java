import java.util.Scanner;

/*
 * Operadores de atribuição cumulativa
 * 
 * a += b;	| a = a + b;
 * a -= b;	| a = a - b;
 * a *= b;	| a = a * b;
 * a /= b;	| a = a / b;
 * a %= b;	| a = a % b;
 */

public class AtribuicaoCumulativa {
		
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int minutos = sc.nextInt();
		
		double conta = 50.00;
		
		if (minutos > 100) {
			conta += (minutos - 100) * 2.0;
		}

		System.out.printf("Valor da conta = R$ %.2f", conta);
		
		sc.close();
	}
} 
