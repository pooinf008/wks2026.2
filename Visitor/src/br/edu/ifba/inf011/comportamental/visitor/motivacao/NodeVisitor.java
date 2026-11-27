package br.edu.ifba.inf011.comportamental.visitor.motivacao;

public interface NodeVisitor {
	void visitAssignment(AssignmentNode node);
	void visitVariableRef(VariableRefNode node);
}
