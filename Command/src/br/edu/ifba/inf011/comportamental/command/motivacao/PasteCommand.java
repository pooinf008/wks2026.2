package br.edu.ifba.inf011.comportamental.command.motivacao;

public class PasteCommand implements Command {

	private final Document document;

	public PasteCommand(Document document) {
		if (document == null)
			throw new IllegalArgumentException("O documento não pode ser nulo.");
		this.document = document;
	}

	@Override
	public void execute() {
		this.document.paste();
	}
}
