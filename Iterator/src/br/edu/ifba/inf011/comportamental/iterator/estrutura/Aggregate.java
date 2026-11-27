package br.edu.ifba.inf011.comportamental.iterator.estrutura;

/**
 * Interface Aggregate da seção Estrutura do padrão Iterator (GoF).
 * Define uma interface para criação de um objeto Iterator.
 *
 * @param <T> tipo dos elementos armazenados no agregado
 */
public interface Aggregate<T> {
    Iterator<T> createIterator();
}
