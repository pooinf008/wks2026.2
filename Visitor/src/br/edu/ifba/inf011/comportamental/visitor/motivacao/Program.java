package br.edu.ifba.inf011.comportamental.visitor.motivacao;

import java.util.ArrayList;
import java.util.List;

public class Program {

	private final List<Node> nodes = new ArrayList<>();

	public void addNode(Node node) {
		nodes.add(node);
	}

	public void accept(NodeVisitor visitor) {
		for (Node node : nodes) {
			node.accept(visitor);
		}
	}
	
	public void compile() {
		VariableRefNode x = new VariableRefNode("x", "int");
		VariableRefNode y = new VariableRefNode("y", "int");
		this.addNode(new AssignmentNode(x, y));

		NodeVisitor typeChecker = new TypeCheckingVisitor();
		NodeVisitor codeGenerator = new CodeGeneratingVisitor();

		this.accept(typeChecker);
		this.accept(codeGenerator);		
	}

	public static void main(String[] args) {
		new Program().compile();
	}
}
