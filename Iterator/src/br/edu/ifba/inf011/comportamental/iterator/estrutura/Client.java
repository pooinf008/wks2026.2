package br.edu.ifba.inf011.comportamental.iterator.estrutura;

/**
 * Classe Client da seção Estrutura do padrão Iterator (GoF).
 * Solicita o iterador ao agregado por meio das interfaces Aggregate e Iterator
 * e percorre os elementos sem depender da estrutura interna de ConcreteAggregate.
 */
public class Client {

    public static void main(String[] args) {
        ConcreteAggregate<String> concreteAggregate = new ConcreteAggregate<>();
        concreteAggregate.add("Elemento A");
        concreteAggregate.add("Elemento B");
        concreteAggregate.add("Elemento C");

        Aggregate<String> aggregate = concreteAggregate;
        Iterator<String> iterator = aggregate.createIterator();

        for (iterator.first(); !iterator.isDone(); iterator.next()) {
            System.out.println(iterator.currentItem());
        }
    }
}
