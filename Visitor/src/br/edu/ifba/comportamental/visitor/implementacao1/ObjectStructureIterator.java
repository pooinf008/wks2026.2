package br.edu.ifba.comportamental.visitor.implementacao1;

import java.util.function.Consumer;

public class ObjectStructureIterator implements InternalIterator {

	private final ObjectStructure structure;

	public ObjectStructureIterator(ObjectStructure structure) {
		if (structure == null)
			throw new IllegalArgumentException("A estrutura de objetos não pode ser nula.");
		this.structure = structure;
	}

	@Override
	public void apply(Consumer<Element> operation) {
		if (operation == null)
			throw new IllegalArgumentException("A operação não pode ser nula.");
		for (int i = 0; i < this.structure.size(); i++)
			operation.accept(this.structure.get(i));
	}
}
