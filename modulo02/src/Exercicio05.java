import java.util.Scanner;

/*
 * Com base na tabela abaixo, escreva um programa que leia o código de um item e quantidade deste item. A seguir calcule e mostre o valor da conta a pagar.
 * 
 *Codigo  	Especificação 	 	Preço
 *1  		Cachorro Quente 	R$ 4.00
 *2  		X-Salada 			R$ 4.50
 *3			X-Bacon				R$ 5.00
 *4			Torrada simples		R$ 2.00
 *5			Refrigerante		R$ 1.50
 */
public class Exercicio05 {
	
	public static void main(String[] args) {
		
		int cod, qtd;
		double total;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Informe o código do produto: ");
		cod = sc.nextInt();
		
		System.out.print("Informe a quantidade do produto: ");
		qtd = sc.nextInt();
		
		if (cod == 1) {
			total = qtd * 4.00;
			System.out.printf("O valor a pagar por %d Cachorro Quente é %.2f", qtd, total);
		}
		else if (cod == 2) {
			total = qtd * 4.50;
			System.out.printf("O valor a pagar por %d X-Salada é %.2f", qtd, total);
		}
		else if (cod == 3) {
			total = qtd * 5.00;
			System.out.printf("O valor a pagar por %d X-Bacon é %.2f", qtd, total);
		}
		else if (cod == 4) {
			total = qtd * 2.00;
			System.out.printf("O valor a pagar por %d Torrada simples é %.2f", qtd, total);
		}
		else {
			total = qtd * 1.50;
			System.out.printf("O valor a pagar por %d Refrigerantes é %.2f", qtd, total);
		}
		
		sc.close();
	}
}
