package br.edu.ifba.inf011.comportamental.visitor.motivacao;

public class AssignmentNode implements Node {

	private final VariableRefNode leftHandSide;
	private final VariableRefNode rightHandSide;

	public AssignmentNode(VariableRefNode leftHandSide, VariableRefNode rightHandSide) {
		this.leftHandSide = leftHandSide;
		this.rightHandSide = rightHandSide;
	}

	@Override
	public void accept(NodeVisitor visitor) {
		visitor.visitAssignment(this);
	}

	public VariableRefNode getLeftHandSide() {
		return leftHandSide;
	}

	public VariableRefNode getRightHandSide() {
		return rightHandSide;
	}
}
