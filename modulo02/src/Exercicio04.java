import java.util.Scanner;

/*
 * Leia a hora inicial e a hora final de um jogo. A seguir calcule a duração do jogo, sabendo que o mesmo pode começar em um dia e terminar em outro, tendo uma duração
 * mínima de 1 hora e máxima de 24 horas.
 */
public class Exercicio04 {
	
	public static void main(String[] args) {
		
		int horaInicial, horaFinal, duracao;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite a hora inicial: ");
		horaInicial = sc.nextInt();
		
		System.out.print("Digite a hora final: ");
		horaFinal = sc.nextInt();
		
		if (horaInicial == horaFinal) {
			duracao = 24;
			System.out.printf("O jogo durou %d horas.", duracao);
		}
		else if (horaInicial > horaFinal) {
			duracao = 24 - (horaInicial - horaFinal);
			System.out.printf("O jogo durou %d horas.", duracao);
			
		}
		else {
			duracao = horaFinal - horaInicial;
			System.out.printf("O jogo durou %d horas.", duracao);
		}
		
		sc.close();
	}
}
