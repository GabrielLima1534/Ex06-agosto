package Ex1;

public class Pessoa {
		
		private String nome;
		private int idade;
		
			public Pessoa(String nome, int idade) {
				this.nome = nome;
				this.idade = idade;
				}
			public String getNome() {
				return nome;
				}	
			public int getIdade() {
				if (idade < 0) {
					System.out.println("Idade inválida");
					return idade = 0;
				}else {
					return idade;
			    }
			}
			@Override
			public String toString() {
				return "Pessoa [nome=" + nome + ", idade=" + idade + "]";
			}
			

}
