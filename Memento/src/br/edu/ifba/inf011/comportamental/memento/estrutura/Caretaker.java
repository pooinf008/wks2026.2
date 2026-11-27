package br.edu.ifba.inf011.comportamental.memento.estrutura;

/**
 * Participante Caretaker (estrutura GoF).
 *
 * <p>É responsável pela custódia do {@link Memento}, mas nunca opera sobre o conteúdo do
 * memento nem o examina.</p>
 */
public class Caretaker {

    private Memento memento;

    public void setMemento(Memento memento) {
        this.memento = memento;
    }

    public Memento getMemento() {
        return memento;
    }
}
