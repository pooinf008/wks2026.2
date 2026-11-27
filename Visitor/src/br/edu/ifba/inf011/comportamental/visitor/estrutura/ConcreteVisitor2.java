package br.edu.ifba.inf011.comportamental.visitor.estrutura;

public class ConcreteVisitor2 implements Visitor {

	@Override
	public void visitConcreteElementA(ConcreteElementA concreteElementA) {
		System.out.println("ConcreteVisitor2 visitando " + concreteElementA.operationA());
	}

	@Override
	public void visitConcreteElementB(ConcreteElementB concreteElementB) {
		System.out.println("ConcreteVisitor2 visitando " + concreteElementB.operationB());
	}
}
