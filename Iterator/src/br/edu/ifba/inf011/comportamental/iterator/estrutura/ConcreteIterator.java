package br.edu.ifba.inf011.comportamental.iterator.estrutura;

import java.util.NoSuchElementException;

/**
 * Classe ConcreteIterator da seção Estrutura do padrão Iterator (GoF).
 * Implementa a interface Iterator e mantém o controle da posição corrente
 * durante a travessia do ConcreteAggregate.
 *
 * @param <T> tipo dos elementos percorridos
 */
public class ConcreteIterator<T> implements Iterator<T> {

    private final ConcreteAggregate<T> aggregate;
    private int current = 0;

    public ConcreteIterator(ConcreteAggregate<T> aggregate) {
        this.aggregate = aggregate;
    }

    @Override
    public void first() {
        current = 0;
    }

    @Override
    public void next() {
        if (!isDone()) {
            current++;
        }
    }

    @Override
    public boolean isDone() {
        return current >= aggregate.count();
    }

    @Override
    public T currentItem() {
        if (isDone()) {
            throw new NoSuchElementException("Travessia concluída: não há elemento corrente.");
        }
        return aggregate.get(current);
    }
}
