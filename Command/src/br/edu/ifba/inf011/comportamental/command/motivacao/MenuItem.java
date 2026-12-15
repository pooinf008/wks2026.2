package br.edu.ifba.inf011.comportamental.command.motivacao;

public class MenuItem {

	private final String name;
	private final Command command;

	public MenuItem(String name, Command command) {
		if (command == null)
			throw new IllegalArgumentException("O comando não pode ser nulo.");
		this.name = name;
		this.command = command;
	}

	public String getName() {
		return this.name;
	}

	public void clicked() {
		this.command.execute();
	}
}
