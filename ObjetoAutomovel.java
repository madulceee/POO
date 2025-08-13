package POO;

public class ObjetoAutomovel {

	public static void main(String[] args) {
		//Criação de dois objetos diferentes
		Automovel automovel1 = new Automovel ();
		Automovel automovel2 = new Automovel ();
		
		//Estou atribuindo valores especificos dos atributos, que são caracteristicas ao automovel1
		automovel1.setModelo("Fiat Argo");
		automovel1.setCor("Branco");
		automovel1.setPlaca("EAO556");
		automovel1.setAno("2024");
		
		//Estou atribuindo valores especificos dos atributos, que são caracteristicas ao automovel2
		automovel2.setModelo("Lancer");
		automovel2.setCor("Amarelo");
		automovel2.setPlaca("FGF102");
		automovel2.setAno("2024");
		
		//System.out.println(...) exibe texto no console.
		//O primeiro println mostra um título para organizar a saída.
        //Depois, cada get lê o valor do atributo do automovel1 e exibe.
		System.out.println("----- OBJETO 1 -----");
		System.out.println(automovel1.getModelo());
		System.out.println(automovel1.getCor());
		System.out.println(automovel1.getPlaca());
		System.out.println(automovel1.getAno());
		System.out.println(automovel1.acelerar());
		
		System.out.println("----- OBJETO 2 -----");
		System.out.println(automovel2.getModelo());
		System.out.println(automovel2.getCor());
		System.out.println(automovel2.getPlaca());
		System.out.println(automovel2.getAno());
		System.out.println(automovel1.acionarLimpador());
		

	}

}
