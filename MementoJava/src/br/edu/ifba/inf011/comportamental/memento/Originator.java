package br.edu.ifba.inf011.comportamental.memento;

public class Originator {

    private String state;
     

    public void setState(String state) {
        this.state = state;
    }

    public String getState() {
        return this.state;
    }

    public Narrow snapshot() {
        return new ConcreteMemento(this.state);
    }

    public void restore(Narrow memento) {
    	if(memento == null)
    		return;
        if (!(memento instanceof ConcreteMemento concrete))
        	throw new IllegalArgumentException("Memento inválido ou desconhecido!");
        this.state = concrete.savedState();
    }

    private record ConcreteMemento(String savedState) implements Narrow {
    }
}