import java.util.Scanner;

/*
 * Exercício 04 - Fazer um programa que leia o número de um funcionário, seu número de horas trabalhadas, o valor que recebe por
 * hora e calcula o salário desse funcionário. A seguir, mostre o número e o salário do funcionário, com duas casas
 * decimais.
 */
public class Exercicio04 {
	
	public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
    
    int num_funcionario, horas_trabalhadas;
    double valor_hora, salario;

    // Entrada de dados
    System.out.println("\n==== Vamos calcular o seu salário ====\n");

    System.out.print("Informe sua matricula: ");
    num_funcionario = sc.nextInt();
    
    System.out.print("Informe o seu número de horas trabalhadas: ");
    horas_trabalhadas = sc.nextInt();
    
    System.out.print("Por último informe o valor que recebe por hora: ");
    valor_hora = sc.nextDouble();

    // Processamento
    salario = valor_hora * horas_trabalhadas;

    // Saída de dados
    System.out.printf("\nFuncionário da matricula %d, o seu salário é igual a R$ %.2f", num_funcionario, salario);

    sc.close();
	    
	}
}
