package br.edu.ifba.comportamental.visitor.implementacao1;

public class ConcreteElementA implements Element {

	@Override
	public void accept(Visitor visitor) {
		visitor.visitConcreteElementA(this);
	}

	public String operationA() {
		return "ConcreteElementA.operationA()";
	}
}
