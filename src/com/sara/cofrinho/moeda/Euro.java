package com.sara.cofrinho.moeda;

import com.sara.cofrinho.api.CotacaoAPI;

public class Euro extends Moeda {

	public Euro(double valor) {
		super(valor);
	}

	@Override
	public void info() {
		System.out.println("Valor em euro: €" + this.valor);
	}

	@Override
	public double converter() {
		return this.valor * CotacaoAPI.getCotacao("EUR");
	}
	
}
