package br.edu.ifba.inf011.comportamental.command.estrutura;

/**
 * Classe Client da seção Estrutura do padrão Command (GoF).
 * Cria um objeto ConcreteCommand e define o seu Receiver.
 */
public class Client {

    public static void main(String[] args) {
        Receiver receiver = new Receiver();
        Command command = new ConcreteCommand(receiver);

        Invoker invoker = new Invoker();
        invoker.setCommand(command);
        invoker.invoke();
    }
}
