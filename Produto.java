package Ex2;

public class Produto {
	private String nome;
	private double preco;
	
	    public Produto (String nome, double preco) {
			this.nome = nome;
			this.preco = preco;
			}
	    public String getNome() {
			return nome;
			}	
	    public double getPreco() {
	    	return preco;
	    }
	    public void aplicarDesconto(double porcentagem) { 
	        if (porcentagem < 0 || porcentagem > 100) {
	            System.out.println("Porcentagem inválida");
	            return;
	        }
	        preco = preco - (preco * porcentagem / 100);
	    }
		@Override
		public String toString() {
			return "Produto [nome=" + nome + ", preco=" + preco + "]";
		}
}
