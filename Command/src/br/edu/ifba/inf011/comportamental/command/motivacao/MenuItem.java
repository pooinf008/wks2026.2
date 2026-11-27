package br.edu.ifba.inf011.comportamental.command.motivacao;

/**
 * Classe MenuItem da seção Motivação do padrão Command (GoF).
 * Atua como Invoker: ao ser clicado, delega a execução para o Command associado.
 */
public class MenuItem {

    private final String label;
    private Command command;

    public MenuItem(String label, Command command) {
        this.label = label;
        this.command = command;
    }

    public String getLabel() {
        return label;
    }

    public void setCommand(Command command) {
        this.command = command;
    }

    public void clicked() {
        System.out.println("MenuItem '" + label + "' clicado.");
        if (command != null) {
            command.execute();
        }
    }
}
