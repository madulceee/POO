package POO;

public class Automovel {
	
	//Aqui estou declarando as váriaveis
	String modelo;
	String cor;
	String placa;
	String ano;
	
	//O get permite acessar o valor do modelo de fora da classe.
    //O return modelo devolve o valor armazenado.
	public String getModelo() {
		return modelo;
	}
	//Esse é o set para modelo.
    //Ele recebe um valor e armazena no atributo da classe.
	//this.modelo =pegue o valor que veio no parâmetro e atribua ao atributo da classe
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public String getPlaca() {
		return placa;
	}
	public void setPlaca(String placa) {
		this.placa = placa;
	}
	public String getAno() {
		return ano;
	}
	public void setAno(String ano) {
		this.ano = ano;
	}
	//só imprimir na tela
	public String acelerar() {
		return "acelerando";
	}
	public String estacionar() {
		return "estacionando";
	}
	public String acionarLimpador() {
		return "acionando limpador";
	}
	public int acionarTurbo() {
		return 25;
		
		
	}

}
