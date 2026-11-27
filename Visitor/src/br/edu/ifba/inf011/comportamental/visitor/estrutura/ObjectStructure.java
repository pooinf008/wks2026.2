package br.edu.ifba.inf011.comportamental.visitor.estrutura;

import java.util.ArrayList;
import java.util.List;

public class ObjectStructure {

	private final List<Element> elements = new ArrayList<>();

	public void attach(Element element) {
		elements.add(element);
	}

	public void detach(Element element) {
		elements.remove(element);
	}

	public void accept(Visitor visitor) {
		for (Element element : elements) {
			element.accept(visitor);
		}
	}
}
