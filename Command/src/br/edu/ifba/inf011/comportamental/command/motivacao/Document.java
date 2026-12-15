package br.edu.ifba.inf011.comportamental.command.motivacao;

public class Document {

	private final String name;

	public Document(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

	public void open() {
		System.out.println("Document [" + this.name + "] executando open().");
	}

	public void paste() {
		System.out.println("Document [" + this.name + "] executando paste().");
	}
}
