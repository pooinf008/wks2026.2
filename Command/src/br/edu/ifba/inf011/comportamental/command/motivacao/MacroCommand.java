package br.edu.ifba.inf011.comportamental.command.motivacao;

import java.util.ArrayList;
import java.util.List;

public class MacroCommand implements Command {

	private final List<Command> cmds = new ArrayList<>();

	public void add(Command command) {
		if (command == null) {
			throw new IllegalArgumentException("O comando não pode ser nulo.");
		}
		this.cmds.add(command);
	}

	public void remove(Command command) {
		this.cmds.remove(command);
	}

	@Override
	public void execute() {
		for (Command c : this.cmds)
			c.execute();
	}
}
