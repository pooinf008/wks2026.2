package br.edu.ifba.inf011.comportamental.memento;

public class Client {

	private Originator originator;
    private Caretaker caretaker;
	
	public Client() {
		this.originator = new Originator();
		this.caretaker = new Caretaker();
	}	
	
    
	public void run(){

		this.originator.setState("Versão 1.0 - Rascunho Inicial");
		this.caretaker.pushMemento(originator.snapshot());

		this.originator.setState("Versão 1.1 - Ajuste de Parágrafos");
		this.caretaker.pushMemento(originator.snapshot());

        originator.setState("Versão 2.0 - Conteúdo Modificado Erroneamente");

        Narrow snapshot = caretaker.popMemento();
//        ((Originator.ConcreteMemento) snapshot).savedState();


        System.out.println(this.originator.getState());
        originator.restore(snapshot); 
        System.out.println(this.originator.getState());
        originator.restore(caretaker.popMemento());
        System.out.println(this.originator.getState());
    }	
	
	
	public static void main(String[] args) {
		new Client().run();
	}

}
