package br.edu.ifba.inf011.comportamental.command.motivacao;

public class Client {

	public void run() {
		Application application = new Application();
		Document document = new Document("notas.txt");
		application.add(document);

		Command openCommand = new OpenCommand(application, "relatorio.txt");
		Command pasteCommand = new PasteCommand(document);

		MacroCommand macroCommand = new MacroCommand();
		macroCommand.add(openCommand);
		macroCommand.add(pasteCommand);

		MenuItem openItem = new MenuItem("Open", openCommand);
		MenuItem pasteItem = new MenuItem("Paste", pasteCommand);
		MenuItem macroItem = new MenuItem("Open & Paste (Macro)", macroCommand);

		Menu menu = new Menu("File / Edit");
		menu.add(openItem);
		menu.add(pasteItem);
		menu.add(macroItem);

		System.out.println("--- Clicando em Open ---");
		openItem.clicked();

		System.out.println("\n--- Clicando em Paste ---");
		pasteItem.clicked();

		System.out.println("\n--- Clicando em MacroCommand ---");
		macroItem.clicked();
	}

	public static void main(String[] args) {
		new Client().run();
	}
}
