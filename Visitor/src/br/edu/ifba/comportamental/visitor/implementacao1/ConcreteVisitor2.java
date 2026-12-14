package br.edu.ifba.comportamental.visitor.implementacao1;

public class ConcreteVisitor2 implements Visitor {

	@Override
	public void visitConcreteElementA(ConcreteElementA elementA) {
		System.out.println("ConcreteVisitor2 visitando " + elementA.operationA());
	}

	@Override
	public void visitConcreteElementB(ConcreteElementB elementB) {
		System.out.println("ConcreteVisitor2 visitando " + elementB.operationB());
	}
}
