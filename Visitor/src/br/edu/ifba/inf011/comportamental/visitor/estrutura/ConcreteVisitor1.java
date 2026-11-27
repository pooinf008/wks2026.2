package br.edu.ifba.inf011.comportamental.visitor.estrutura;

public class ConcreteVisitor1 implements Visitor {

	@Override
	public void visitConcreteElementA(ConcreteElementA concreteElementA) {
		System.out.println("ConcreteVisitor1 visitando " + concreteElementA.operationA());
	}

	@Override
	public void visitConcreteElementB(ConcreteElementB concreteElementB) {
		System.out.println("ConcreteVisitor1 visitando " + concreteElementB.operationB());
	}
}
