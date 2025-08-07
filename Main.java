package Ex1;

import java.util.Scanner;

import Ex1.Pessoa;

public class Main {
	
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("speak your name: ");
		
		String nome = sc.nextLine();
		
		System.out.println("Speak your age: ");
		
		int idade = sc.nextInt();
		
		Pessoa ps1 = new Pessoa(nome, idade);
		
		System.out.println(ps1.toString());
		System.out.println(ps1.getIdade());
		
				
	}

}

