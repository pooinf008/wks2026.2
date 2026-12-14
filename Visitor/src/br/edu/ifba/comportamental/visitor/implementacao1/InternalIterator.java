package br.edu.ifba.comportamental.visitor.implementacao1;

import java.util.function.Consumer;

public interface InternalIterator {
	public void apply(Consumer<Element> operation);
}
