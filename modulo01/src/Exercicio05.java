import java.util.Scanner;

/*
 * Exercício 05 - Fazer um programa para ler o código de uma peça 1, o número de peças 1, o valor unitário de cada peça 1, o
 * código de uma peça 2, o número de peças 2 e o valor unitário de cada peça 2. Calcule e mostre o valor a ser pago.
 */
public class Exercicio05 {

	public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int codPeca1, codPeca2;
    int qtdPeca1, qtdPeca2;
    
    double valorPeca1, valorPeca2;
    double totalPeca1, totalPeca2;
    double totalGeral;
    
    // Entrada de dados
    System.out.println("\n==== Vamos calcular o total da sua compra ====\n");

    System.out.print("Digite o código da 1° peça: ");
    codPeca1 = sc.nextInt();
    
    System.out.print("Digite a quantidade de peças da 1°: ");
    qtdPeca1 = sc.nextInt();
    
    System.out.print("Digite o preço da 1° peça: ");
    valorPeca1 = sc.nextDouble();

    System.out.print("\nDigite o código da 2° peça: ");
    codPeca2 = sc.nextInt();
    
    System.out.print("Digite a quantidade de peças da 2°: ");
    qtdPeca2 = sc.nextInt();
    
    System.out.print("Digite o preço da 2° peça: ");
    valorPeca2 = sc.nextDouble();

    // Processamento
    totalPeca1 = qtdPeca1 * valorPeca1;
    totalPeca2 = qtdPeca2 * valorPeca2;
    totalGeral = totalPeca1 + totalPeca2;

    // Saída
    System.out.println("\n==== Total da Compra ====\n");
    System.out.printf("cod | qtd |   vlr   |  total\n");
    System.out.printf("%d  |  %d  |  %.2f  |  %.2f%n", codPeca1, qtdPeca1, valorPeca1, totalPeca1);
    System.out.printf("%d  |  %d  |  %.2f  |  %.2f%n", codPeca2, qtdPeca2, valorPeca2, totalPeca2);
    System.out.printf("Valor a pagar: %.2f", totalGeral);      
    
    sc.close();

    }
}
