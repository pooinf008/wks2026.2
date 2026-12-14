package br.edu.ifba.comportamental.visitor.implementacao1;

public class Client {

	public void run() {
		ObjectStructure objectStructure = new ObjectStructure();
		objectStructure.attach(new ConcreteElementA());
		objectStructure.attach(new ConcreteElementB());

		Visitor visitor1 = new ConcreteVisitor1();
		
		InternalIterator iterator = objectStructure.createIterator();
		iterator.apply(element -> element.accept(visitor1));
		
	}

	public static void main(String[] args) {
		new Client().run();
	}
}
