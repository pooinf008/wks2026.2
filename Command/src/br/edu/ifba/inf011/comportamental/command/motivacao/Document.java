package br.edu.ifba.inf011.comportamental.command.motivacao;

/**
 * Classe Document da seção Motivação do padrão Command (GoF).
 * Representa um documento manipulado pela aplicação (Receiver das operações de documento).
 */
public class Document {

    private final String name;

    public Document(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void open() {
        System.out.println("Document '" + name + "': aberto.");
    }

    public void paste() {
        System.out.println("Document '" + name + "': conteúdo colado.");
    }
}
