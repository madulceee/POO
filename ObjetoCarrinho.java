package POO;

public class ObjetoCarrinho {

	public static void main(String[] args) {
		Carrinho carrinho = new Carrinho ();
		
		carrinho.setCor("Cinza");
		carrinho.setMarca("TES");
		carrinho.setMaterial("Metal");
		carrinho.setPeso(40);
		
		System.out.println("----- CARRINHO DE NOTEBOOK -----");
		System.out.println(carrinho.getCor());
		System.out.println(carrinho.getMarca());
		System.out.println(carrinho.getMaterial());
		System.out.println(carrinho.getPeso());
		System.out.println(carrinho.trancado());
		System.out.println(carrinho.abertoPortas());
		System.out.println(carrinho.desencadeado());
		System.out.println(carrinho.fechadoPortas());
		
		
		

	}

}
