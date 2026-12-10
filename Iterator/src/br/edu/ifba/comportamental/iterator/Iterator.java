package br.edu.ifba.comportamental.iterator;

import java.util.function.IntUnaryOperator;

public interface Iterator {
	public void first();
	public void next();
	public boolean isDone();
	public int currentItem();

	public default void apply(IntUnaryOperator operacao) {
		throw new UnsupportedOperationException("Operação suportada apenas por iterador interno.");
	}
}
