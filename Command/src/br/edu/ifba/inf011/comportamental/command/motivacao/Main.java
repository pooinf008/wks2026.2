package br.edu.ifba.inf011.comportamental.command.motivacao;

/**
 * Classe de demonstração do cenário da seção Motivação do padrão Command (GoF).
 */
public class Main {

    public static void main(String[] args) {
        Application application = new Application();
        Document doc = new Document("Relatorio.txt");
        application.add(doc);

        Command openCommand = new OpenCommand(application, "NovoArquivo.txt");
        Command pasteCommand = new PasteCommand(doc);

        MacroCommand macroCommand = new MacroCommand();
        macroCommand.add(openCommand);
        macroCommand.add(pasteCommand);

        Menu fileMenu = new Menu("Arquivo");
        MenuItem openItem = new MenuItem("Abrir", openCommand);
        MenuItem pasteItem = new MenuItem("Colar", pasteCommand);
        MenuItem macroItem = new MenuItem("Macro Abrir e Colar", macroCommand);

        fileMenu.add(openItem);
        fileMenu.add(pasteItem);
        fileMenu.add(macroItem);

        openItem.clicked();
        pasteItem.clicked();
        macroItem.clicked();
    }
}
