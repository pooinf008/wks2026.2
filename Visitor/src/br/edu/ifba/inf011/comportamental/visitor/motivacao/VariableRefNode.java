package br.edu.ifba.inf011.comportamental.visitor.motivacao;

public class VariableRefNode implements Node {

	private final String name;
	private final String type;

	public VariableRefNode(String name, String type) {
		this.name = name;
		this.type = type;
	}

	@Override
	public void accept(NodeVisitor visitor) {
		visitor.visitVariableRef(this);
	}

	public String getName() {
		return name;
	}

	public String getType() {
		return type;
	}
}
