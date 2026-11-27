package br.edu.ifba.inf011.comportamental.iterator.motivacao;

import java.util.ArrayList;

/**
 * Classe List da seção Motivação do padrão Iterator (GoF).
 * Implementa AbstractList utilizando uma representação interna indexada
 * e instancia ListIterator em createIterator().
 *
 * @param <T> tipo dos elementos armazenados na lista
 */
public class List<T> extends AbstractList<T> {

    private final java.util.List<T> elements = new ArrayList<>();

    @Override
    public Iterator<T> createIterator() {
        return new ListIterator<>(this);
    }

    @Override
    public int count() {
        return elements.size();
    }

    @Override
    public void append(T item) {
        elements.add(item);
    }

    @Override
    public T get(int index) {
        return elements.get(index);
    }
}
