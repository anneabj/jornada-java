/*
 * Escreva um programa para ler as coordenadas (X,Y) de uma quantidade indeterminada de pontos no sistema cartesiano. Para cada ponto escrever o quadrante a que ele pertence.
 * O algoritmo será encerrado quando pelo menos uma de duas coordenadas for NULA (nesta situação sem escrever mensagem alguma).
 */

import java.util.Scanner;

public class Exercicio02 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int x, y;
		
		System.out.print("Informe o valor de X: ");
		x = sc.nextInt();
		
		System.out.print("Informe o valor de Y: ");
		y = sc.nextInt();
		
		while (x != 0 && y != 0) {
			
			if (x > 0 && y > 0) {
				System.out.println("1° Quadrante");
			}
			else if (x < 0 && y > 0) {
				System.out.println("2° Quadrante");
			}
			else if (x < 0 && y < 0) {
				System.out.println("3° Quadrante");
			}
			else {
				System.out.println("4° Quadrante");
			}
			
			System.out.print("Informe o valor de X: ");
			x = sc.nextInt();
			
			System.out.print("Informe o valor de Y: ");
			y = sc.nextInt();
			
		}
		
		sc.close();
	}
}
