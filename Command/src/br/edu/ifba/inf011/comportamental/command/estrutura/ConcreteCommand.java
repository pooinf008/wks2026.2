package br.edu.ifba.inf011.comportamental.command.estrutura;

/**
 * Classe ConcreteCommand da seção Estrutura do padrão Command (GoF).
 * Define uma ligação entre um objeto Receiver e uma ação,
 * implementando execute() por meio da invocação da operação correspondente em Receiver.
 */
public class ConcreteCommand implements Command {

    private final Receiver receiver;
    private Object state;

    public ConcreteCommand(Receiver receiver) {
        this.receiver = receiver;
    }

    public ConcreteCommand(Receiver receiver, Object state) {
        this.receiver = receiver;
        this.state = state;
    }

    public Object getState() {
        return state;
    }

    public void setState(Object state) {
        this.state = state;
    }

    @Override
    public void execute() {
        receiver.action();
    }
}
