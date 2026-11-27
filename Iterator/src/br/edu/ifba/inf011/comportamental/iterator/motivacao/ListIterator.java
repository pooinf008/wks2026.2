package br.edu.ifba.inf011.comportamental.iterator.motivacao;

import java.util.NoSuchElementException;

/**
 * Classe ListIterator da seção Motivação do padrão Iterator (GoF).
 * Implementa a interface Iterator para percorrer objetos List,
 * mantendo de forma independente a posição corrente da travessia.
 *
 * @param <T> tipo dos elementos percorridos
 */
public class ListIterator<T> implements Iterator<T> {

    private final List<T> list;
    private int current = 0;

    public ListIterator(List<T> list) {
        this.list = list;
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
        return current >= list.count();
    }

    @Override
    public T currentItem() {
        if (isDone()) {
            throw new NoSuchElementException("Travessia concluída: não há elemento corrente.");
        }
        return list.get(current);
    }
}
