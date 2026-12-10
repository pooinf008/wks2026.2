package br.edu.ifba.comportamental.iterator;

import java.util.function.IntUnaryOperator;

public class IteratorInterno implements Iterator {

	private final Agregate agregate;

	public IteratorInterno(Agregate agregate) {
		if (agregate == null)
			throw new IllegalArgumentException("O agregado não pode ser nulo.");
		this.agregate = agregate;
	}

	@Override
	public void apply(IntUnaryOperator operacao) {
		if (operacao == null)
			throw new IllegalArgumentException("A função não pode ser nula.");
		for (int i = 0; i < this.agregate.count(); i++) {
			this.agregate.set(i, operacao.applyAsInt(this.agregate.get(i)));
		}
	}

	@Override
	public void first() {
		throw new UnsupportedOperationException("Iterador interno não suporta controle externo de iteração.");
	}

	@Override
	public void next() {
		throw new UnsupportedOperationException("Iterador interno não suporta controle externo de iteração.");
	}

	@Override
	public boolean isDone() {
		throw new UnsupportedOperationException("Iterador interno não suporta controle externo de iteração.");
	}

	@Override
	public int currentItem() {
		throw new UnsupportedOperationException("Iterador interno não suporta controle externo de iteração.");
	}
}
