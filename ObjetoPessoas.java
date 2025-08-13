package POO;

public class ObjetoPessoas {

	public static void main(String[] args) {
		// Criando objetos da classe Pessoas
		Pessoa pessoa1 = new Pessoa ();
		Pessoa pessoa2 = new Pessoa ();
		
		//objeto1
		pessoa1.setNome("I'm Cruise");
		pessoa1.setIdade(60);
		pessoa1.setEndereco("California, USA");
		pessoa1.setProfissao("Ator");
		pessoa1.setCPF(" 111.444.777-05");
		pessoa1.setRG("23.600.109-7");
		
		//objeto2
		pessoa2.setNome("Messi");
		pessoa2.setIdade(35);
		pessoa2.setEndereco("Miami, USA");
		pessoa2.setProfissao("Ator");
		pessoa2.setCPF(" 456.541.227-07");
		pessoa2.setRG("53.748.333-9");
		
		//chamando o metodo get para apresentar os objetos
		System.out.println("----- OBJETO 1 -----");
		System.out.println(pessoa1.getNome());
		System.out.println(pessoa1.getIdade());
		System.out.println(pessoa1.getEndereco());
		System.out.println(pessoa1.getProfissao());
		System.out.println(pessoa1.getCPF());
		System.out.println(pessoa1.getRG());
		
		System.out.println("----- OBJETO 2 -----");
		System.out.println(pessoa2.getNome());
		System.out.println(pessoa2.getIdade());
		System.out.println(pessoa2.getEndereco());
		System.out.println(pessoa2.getProfissao());
		System.out.println(pessoa2.getCPF());
		System.out.println(pessoa2.getRG());
		
	}

}
