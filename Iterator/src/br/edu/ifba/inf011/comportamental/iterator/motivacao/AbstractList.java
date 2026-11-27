package br.edu.ifba.inf011.comportamental.iterator.motivacao;

/**
 * Classe abstrata AbstractList da seção Motivação do padrão Iterator (GoF).
 * Define uma interface comum para listas e declara o Factory Method
 * createIterator() para permitir iteração polimórfica sobre diferentes
 * representações concretas de lista (como List e SkipList).
 *
 * @param <T> tipo dos elementos armazenados na lista
 */
public abstract class AbstractList<T> {

    public abstract Iterator<T> createIterator();

    public abstract int count();

    public abstract void append(T item);

    public abstract T get(int index);
}
