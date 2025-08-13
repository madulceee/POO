package POO;

public class Carrinho {
	
	String cor;
	String marca;
	String material;
	int peso;
	
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getMaterial() {
		return material;
	}
	public void setMaterial(String material) {
		this.material = material;
	}
	public int getPeso() {
		return peso;
	}
	public void setPeso(int peso) {
		this.peso = peso;
	}
	public String trancado() {
		return "trancando";
	}
	public String abertoPortas() {
		return "abrindo";
	}
	public String desencadeado() {
		return "Desencadeando";
	}
	public String fechadoPortas() {
		return "fechando";
	}

}
