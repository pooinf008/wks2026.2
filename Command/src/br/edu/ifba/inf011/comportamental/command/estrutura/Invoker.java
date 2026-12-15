package br.edu.ifba.inf011.comportamental.command.estrutura;

public class Invoker {

	private Command command;

	public void storeCommand(Command command) {
		this.command = command;
	}

	public void invoke() {
		if (this.command == null) {
			throw new IllegalStateException("Nenhum comando armazenado no Invoker.");
		}
		this.command.execute();
	}
}
