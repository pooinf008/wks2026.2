package br.edu.ifba.inf011.comportamental.iterator.motivacao;

/**
 * Interface Iterator da seção Motivação do padrão Iterator (GoF).
 * Define a interface para acessar e percorrer os elementos de uma lista,
 * retirando do agregado a responsabilidade de manter o estado da travessia.
 *
 * @param <T> tipo dos elementos percorridos
 */
public interface Iterator<T> {
    void first();
    void next();
    boolean isDone();
    T currentItem();
}
