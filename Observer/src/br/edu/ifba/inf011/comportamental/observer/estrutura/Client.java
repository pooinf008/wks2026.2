package br.edu.ifba.inf011.comportamental.observer.estrutura;

/**
 * Classe cliente para demonstrar a estrutura e colaborações do padrão Observer
 * conforme o livro GoF.
 */
public class Client {

    public static void main(String[] args) {
        System.out.println("=========================================================");
        System.out.println(" DEMONSTRAÇÃO: OBSERVER (ESTRUTURA GOF)                  ");
        System.out.println("=========================================================\n");

        ConcreteSubject subject = new ConcreteSubject();

        ConcreteObserver observer1 = new ConcreteObserver("Observador 1", subject);
        ConcreteObserver observer2 = new ConcreteObserver("Observador 2", subject);

        subject.attach(observer1);
        subject.attach(observer2);

        System.out.println("--- Alterando estado do Subject para 'Estado A' ---");
        subject.setState("Estado A");

        System.out.println("\n--- Desanexando Observador 1 e alterando estado para 'Estado B' ---");
        subject.detach(observer1);
        subject.setState("Estado B");

        System.out.println("\n=========================================================");
    }
}
