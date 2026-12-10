import java.util.Scanner;

/*
 * Em um país imaginário denominado Lisarb, todos os habitantes ficam felizes em pagar seus impostos, pois sabem que nele não existem políticos corruptos e os recursos
 * arrecadados são utilizados em benefício da população, sem qualquer desvio. A moeda deste país é Rombus, cujo o símbolo é o R$.
 * 
 * Leia um valor com duas casas decimais, equivalente ao salário de uma pessoa de Lisarb. Em seguida, calcule e mostre o valor que esta pessoa deve pagar de Imposto de Renda,
 * segundo a tabela abaixo.
 * 
 * Renda							|Imposto de Renda
 * de 0.00 a R$ 2000.00				|Isento
 * de R$ 2001.00 até R$ 3000.00		|8%
 * de R$ 3001.00 até R$ 4500.00		|18%
 * acima de R$ 4500.00				|28%
 * 
 * Lembre que, se o salário for R$ 3002.00, a taxa que incide é de 8% apenas sobre R$ 1000.00 pois a faixa de salário que fica de R$ 0.00 até R$ 2000.00 é isenta de Imposto de 
 * Renda. No exemplo fornecido (abaixo) a taxa é de 8% sobre 1000.00 + 18% sobre 2.00, o que resulta em R$ 80.36 no total. O valor deve ser impresso com duas casas decimais.  
 */
public class Exercicio08 {
	
	public static void main(String[] args) {
		
		Double vlrSalario;
		Double imposto;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Informe o valor do Salário: ");
		vlrSalario = sc.nextDouble();
		
		
		if (vlrSalario >= 0 && vlrSalario <= 2000.00 ) {
			System.out.print("\nIsento");
		}
		else if (vlrSalario > 2000.00 && vlrSalario <= 3000.00 ) {
			imposto = (vlrSalario - 2000) * 0.08 ;
			System.out.print(imposto);
		}
		else if (vlrSalario > 3000.00 && vlrSalario <= 4500.00) {
			imposto = ((vlrSalario - 3000) * 0.18) + 1000 * 0.08;
			System.out.print(imposto);
		}
		else {
			imposto = ((((vlrSalario - 4500) * 0.28) + 1500 * 0.18) + 1000 * 0.08);
			System.out.print(imposto);
		}
		sc.close();
	}
}
 