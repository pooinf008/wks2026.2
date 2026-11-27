package br.edu.ifba.inf011.comportamental.command.motivacao;

/**
 * Classe OpenCommand da seção Motivação do padrão Command (GoF).
 * Solicita o nome do documento ao usuário, cria o Document, adiciona-o à Application e o abre.
 */
public class OpenCommand extends Command {

    private final Application application;
    private String response;

    public OpenCommand(Application application) {
        this.application = application;
        this.response = "Documento.txt";
    }

    public OpenCommand(Application application, String response) {
        this.application = application;
        this.response = response;
    }

    protected String askUser() {
        return response;
    }

    @Override
    public void execute() {
        String name = askUser();
        if (name != null) {
            Document document = new Document(name);
            application.add(document);
            document.open();
        }
    }
}
