package br.edu.ifba.inf011.comportamental.visitor.motivacao;

public class CodeGeneratingVisitor implements NodeVisitor {

	@Override
	public void visitAssignment(AssignmentNode node) {
		node.getRightHandSide().accept(this);
		node.getLeftHandSide().accept(this);
		System.out.println("CodeGeneratingVisitor: STORE " + node.getLeftHandSide().getName() + ", " + node.getRightHandSide().getName());
	}

	@Override
	public void visitVariableRef(VariableRefNode node) {
		System.out.println("CodeGeneratingVisitor: LOAD " + node.getName());
	}
}
