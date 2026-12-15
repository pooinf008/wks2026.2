package br.edu.ifba.inf011.comportamental.command.estrutura;

public class Client {

	public void run() {
		Receiver receiver = new Receiver();
		Command command = new ConcreteCommand(receiver);
		Invoker invoker = new Invoker();
		invoker.storeCommand(command);
		invoker.invoke();
	}

	public static void main(String[] args) {
		new Client().run();
	}
}
