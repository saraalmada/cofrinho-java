package com.sara.cofrinho.moeda;

public class Real extends Moeda {

	public Real(double valor) {
		super(valor);
	}

	@Override
	public void info() {
		System.out.println("Valor em real: R$" + this.valor);
	}

	@Override
	public double converter() {
		return this.valor;
	}
	
}
