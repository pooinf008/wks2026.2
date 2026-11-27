package br.edu.ifba.inf011.comportamental.iterator.estrutura;

/**
 * Interface Iterator da seção Estrutura do padrão Iterator (GoF).
 * Define uma interface para acessar e percorrer os elementos de um agregado.
 *
 * @param <T> tipo dos elementos percorridos pelo iterador
 */
public interface Iterator<T> {
    void first();
    void next();
    boolean isDone();
    T currentItem();
}
