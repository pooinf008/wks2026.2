package br.edu.ifba.comportamental.visitor.estrutura;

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

	public void accept(Visitor visitor) {
		for (Element element : this.elements) {
			element.accept(visitor);
		}
	}
}
