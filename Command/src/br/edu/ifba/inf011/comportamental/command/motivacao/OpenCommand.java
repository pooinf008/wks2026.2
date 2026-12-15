package br.edu.ifba.inf011.comportamental.command.motivacao;

public class OpenCommand implements Command {

	private final Application application;
	private final String response;

	public OpenCommand(Application application) {
		this(application, "documento.txt");
	}

	public OpenCommand(Application application, String response) {
		if (application == null)
			throw new IllegalArgumentException("A aplicação não pode ser nula.");
		this.application = application;
		this.response = response;
	}

	protected String askUser() {
		System.out.println("OpenCommand.askUser(): " + this.response);
		return this.response;
	}

	@Override
	public void execute() {
		String name = this.askUser();
		if (name != null && !name.isBlank()) {
			Document document = new Document(name);
			this.application.add(document);
			document.open();
		}
	}
}
