package br.edu.ifba.inf011.comportamental.iterator.estrutura;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe ConcreteAggregate da seção Estrutura do padrão Iterator (GoF).
 * Implementa a interface de criação de Iterator para retornar uma instância
 * do ConcreteIterator adequado.
 *
 * @param <T> tipo dos elementos armazenados no agregado concreto
 */
public class ConcreteAggregate<T> implements Aggregate<T> {

    private final List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public int count() {
        return items.size();
    }

    public T get(int index) {
        return items.get(index);
    }

    @Override
    public Iterator<T> createIterator() {
        return new ConcreteIterator<>(this);
    }
}
