package br.edu.ifba.inf011.comportamental.command.estrutura;

public class ConcreteCommand implements Command {

	private final Receiver receiver;
	private String state;

	public ConcreteCommand(Receiver receiver) {
		this(receiver, "INICIAL");
	}

	public ConcreteCommand(Receiver receiver, String state) {
		if (receiver == null)
			throw new IllegalArgumentException("O receiver não pode ser nulo.");
		this.receiver = receiver;
		this.state = state;
	}

	public String getState() {
		return this.state;
	}

	@Override
	public void execute() {
		this.state = "EXECUTADO";
		this.receiver.action();
	}
}
