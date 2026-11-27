package br.edu.ifba.inf011.comportamental.visitor.estrutura;

public class Client {
	
	
	public void run() {
		ObjectStructure objectStructure = new ObjectStructure();
		objectStructure.attach(new ConcreteElementA());
		objectStructure.attach(new ConcreteElementB());

		Visitor visitor1 = new ConcreteVisitor1();
		Visitor visitor2 = new ConcreteVisitor2();

		objectStructure.accept(visitor1);
		objectStructure.accept(visitor2);		
	}

	public static void main(String[] args) {
		new Client().run();
	}
}
