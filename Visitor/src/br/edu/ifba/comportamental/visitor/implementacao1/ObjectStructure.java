package br.edu.ifba.comportamental.visitor.implementacao1;

import java.util.ArrayList;
import java.util.List;

public class ObjectStructure {

	private final List<Element> elements = new ArrayList<>();

	public void attach(Element element) {
		this.elements.add(element);
	}

	public void detach(Element element) {
		this.elements.remove(element);
	}

	public int size() {
		return this.elements.size();
	}

	protected Element get(int index) {
		return this.elements.get(index);
	}

	public InternalIterator createIterator() {
		return new ObjectStructureIterator(this);
	}


}
