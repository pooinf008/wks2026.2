package br.edu.ifba.inf011.comportamental.memento.estrutura;

/**
 * Demonstração das colaborações descritas na seção Estrutura do padrão Memento (GoF).
 */
public class Main {

    public static void main(String[] args) {
        Originator originator = new Originator();
        Caretaker caretaker = new Caretaker();

        originator.setState("Estado 1");
        System.out.println("Estado inicial: " + originator.getState());

        // Caretaker solicita um Memento ao Originator e o armazena sem inspecioná-lo
        caretaker.setMemento(originator.createMemento());

        originator.setState("Estado 2");
        System.out.println("Estado alterado: " + originator.getState());

        // Caretaker devolve o Memento ao Originator para restaurar o estado anterior
        originator.setMemento(caretaker.getMemento());
        System.out.println("Estado restaurado: " + originator.getState());
    }
}
