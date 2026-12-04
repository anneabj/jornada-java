import java.util.Scanner;

/*
 * Exercício 05 - Fazer um programa para ler o código de uma peça 1, o número de peças 1, o valor unitário de cada peça 1, o
 * código de uma peça 2, o número de peças 2 e o valor unitário de cada peça 2. Calcule e mostre o valor a ser pago.
 */
public class exercicio05 {

	public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int cod_peca1, cod_peca2, qtd_peca1, qtd_peca2;
    double preco_peca1, preco_peca2, totalgeral, total1, total2;

    System.out.println("\n==== Vamos calcular o total da sua compra ====\n");

    System.out.print("Digite o código da 1° peça: ");
    cod_peca1 = sc.nextInt();
    System.out.print("Digite a quantidade de peças da 1°: ");
    qtd_peca1 = sc.nextInt();
    System.out.print("Digite o preço da 1° peça: ");
    preco_peca1 = sc.nextDouble();

    System.out.print("\nDigite o código da 2° peça: ");
    cod_peca2 = sc.nextInt();
    System.out.print("Digite a quantidade de peças da 2°: ");
    qtd_peca2 = sc.nextInt();
    System.out.print("Digite o preço da 2° peça: ");
    preco_peca2 = sc.nextDouble();

    total1 = qtd_peca1 * preco_peca1;
    total2 = qtd_peca2 * preco_peca2;
    totalgeral = total1 + total2;


    System.out.println("\n==== Total da Compra ====\n");
    System.out.printf("cod | qtd |   vlr   |  total\n");
    System.out.printf("%d  |  %d  |  %.2f  |  %.2f%n", cod_peca1, qtd_peca1, preco_peca1, total1);
    System.out.printf("%d  |  %d  |  %.2f  |  %.2f%n", cod_peca2, qtd_peca2, preco_peca2, total2);
    System.out.printf("Valor a pagar: %.2f", totalgeral);      
    
    sc.close();

    }
}
