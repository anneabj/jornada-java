import java.util.Scanner;

/*
 * Leia 2 valores com uma casa decimal (x e y), que devem representar as coordenadas de um ponto em um plano. A seguir, determine qual o quadrante ao qual pertence o ponto, ou
 * se está sobre um dos eixos cartesianos ou na origem (x = y = 0).
 * 
 * Se o ponto estiver na origem, escreva a mensagem "Origem".
 * 
 * Se o ponto estiver sobre um dos eixos escreva "Eixo X" ou "Eixo Y", conforme a situação.
 */
public class Exercicio07 {
	
	public static void main(String[] args) {
		
		Double x, y;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite o valor de x: ");
		x = sc.nextDouble();
		
		System.out.print("Digite o valor de y: ");
		y = sc.nextDouble();
		
		if (x == 0 && y == 0) {
			System.out.println("Origem");
		}
		else if (x == 0 && y != 0) {
			System.out.println("Eixo Y");
		}
		else if (x != 0 && y == 0) {
			System.out.println("Eixo X");
		}
		else if (x > 0 && y > 0) {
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
		
		sc.close();
	}
}
