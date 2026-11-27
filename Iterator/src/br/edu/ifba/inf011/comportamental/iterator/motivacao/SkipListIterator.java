package br.edu.ifba.inf011.comportamental.iterator.motivacao;

import java.util.NoSuchElementException;

/**
 * Classe SkipListIterator da seção Motivação do padrão Iterator (GoF).
 * Implementa a interface Iterator para percorrer objetos SkipList
 * diretamente sobre sua estrutura interna de nós.
 *
 * @param <T> tipo dos elementos percorridos
 */
public class SkipListIterator<T> implements Iterator<T> {

    private final SkipList<T> skipList;
    private SkipList.Node<T> currentNode;

    public SkipListIterator(SkipList<T> skipList) {
        this.skipList = skipList;
        this.currentNode = skipList.getHead();
    }

    @Override
    public void first() {
        currentNode = skipList.getHead();
    }

    @Override
    public void next() {
        if (!isDone()) {
            currentNode = currentNode.next;
        }
    }

    @Override
    public boolean isDone() {
        return currentNode == null;
    }

    @Override
    public T currentItem() {
        if (isDone()) {
            throw new NoSuchElementException("Travessia concluída: não há elemento corrente.");
        }
        return currentNode.value;
    }
}
