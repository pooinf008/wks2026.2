package br.edu.ifba.comportamental.visitor.implementacao1;

public class ConcreteVisitor1 implements Visitor {

	@Override
	public void visitConcreteElementA(ConcreteElementA elementA) {
		System.out.println("ConcreteVisitor1 visitando " + elementA.operationA());
	}

	@Override
	public void visitConcreteElementB(ConcreteElementB elementB) {
		System.out.println("ConcreteVisitor1 visitando " + elementB.operationB());
	}
}
