package br.edu.ifba.inf011.comportamental.iterator.motivacao;

/**
 * Classe SkipList da seção Motivação do padrão Iterator (GoF).
 * Representa uma variação de AbstractList com estrutura interna encadeada
 * distinta de List, retornando um SkipListIterator em createIterator()
 * para que o cliente percorra seus elementos sem conhecer sua representação.
 *
 * @param <T> tipo dos elementos armazenados na SkipList
 */
public class SkipList<T> extends AbstractList<T> {

    static class Node<T> {
        final T value;
        Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size = 0;

    @Override
    public Iterator<T> createIterator() {
        return new SkipListIterator<>(this);
    }

    @Override
    public int count() {
        return size;
    }

    @Override
    public void append(T item) {
        Node<T> node = new Node<>(item);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice inválido: " + index);
        }
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.value;
    }

    Node<T> getHead() {
        return head;
    }
}
