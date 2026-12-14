package br.edu.ifba.comportamental.visitor.estrutura;

public class ConcreteElementB implements Element {

	@Override
	public void accept(Visitor visitor) {
		visitor.visitConcreteElementB(this);
	}

	public String operationB() {
		return "ConcreteElementB.operationB()";
	}
}
