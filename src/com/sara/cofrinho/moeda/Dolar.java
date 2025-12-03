package com.sara.cofrinho.moeda;

import com.sara.cofrinho.api.CotacaoAPI;

public class Dolar extends Moeda {
	
	public Dolar(double valor) {
		super(valor);
	}

	@Override
	public void info() {
		System.out.println("Valor em dólar: $" + this.valor);
	}

	@Override
	public double converter() {
		double cotacao = CotacaoAPI.getCotacao("USD");
		return this.valor * cotacao;
	}
	
}
