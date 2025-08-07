package Ex2;

import java.util.Scanner;

import Ex1.Pessoa;
import Ex2.Produto;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Diga o nome do produto: ");
        
		String nome = sc.nextLine();
		
		System.out.println("Diga o preço do produto: ");
		
		double preco = sc.nextDouble();
		
		System.out.println("Diga o percentual de desconto: ");
		
		double porcentagem = sc.nextDouble();
		
		
		Produto pdt1 = new Produto(nome, preco);
		
		pdt1.aplicarDesconto(porcentagem);


		
		System.out.println(pdt1.toString());
        System.out.println("Preço final com desconto: " + pdt1.getPreco());
		
		
		


        sc.close(); // Boa prática: fechar o scanner após o uso
    }
}
