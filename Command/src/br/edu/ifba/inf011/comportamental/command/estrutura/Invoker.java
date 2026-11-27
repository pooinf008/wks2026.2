package br.edu.ifba.inf011.comportamental.command.estrutura;

/**
 * Classe Invoker da seção Estrutura do padrão Command (GoF).
 * Solicita ao comando a execução da requisição.
 */
public class Invoker {

    private Command command;

    public Invoker() {
    }

    public Invoker(Command command) {
        this.command = command;
    }

    public void setCommand(Command command) {
        this.command = command;
    }

    public void invoke() {
        if (command != null) {
            command.execute();
        }
    }
}
