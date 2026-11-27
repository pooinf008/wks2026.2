package br.edu.ifba.inf011.comportamental.visitor.motivacao;

public class TypeCheckingVisitor implements NodeVisitor {

	@Override
	public void visitAssignment(AssignmentNode node) {
		node.getLeftHandSide().accept(this);
		node.getRightHandSide().accept(this);

		String leftType = node.getLeftHandSide().getType();
		String rightType = node.getRightHandSide().getType();
		if (leftType.equals(rightType)) {
			System.out.println("TypeCheckingVisitor: atribuicao valida (" + leftType + " = " + rightType + ")");
		} else {
			System.out.println("TypeCheckingVisitor: erro de tipo (" + leftType + " != " + rightType + ")");
		}
	}

	@Override
	public void visitVariableRef(VariableRefNode node) {
		System.out.println("TypeCheckingVisitor: verificando variavel '" + node.getName() + "' do tipo " + node.getType());
	}
}
