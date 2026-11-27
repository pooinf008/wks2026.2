package br.edu.ifba.inf011.comportamental.command.motivacao;

/**
 * Classe PasteCommand da seção Motivação do padrão Command (GoF).
 * Encapsula a operação de colar em um Document específico.
 */
public class PasteCommand extends Command {

    private final Document document;

    public PasteCommand(Document document) {
        this.document = document;
    }

    @Override
    public void execute() {
        document.paste();
    }
}
