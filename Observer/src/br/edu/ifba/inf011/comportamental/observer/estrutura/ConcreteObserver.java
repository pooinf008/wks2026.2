package br.edu.ifba.inf011.comportamental.observer.estrutura;

/**
 * Participante: ConcreteObserver (Observador Concreto)
 *
 * Conforme o GoF (seção Estrutura e Participantes):
 * - Mantém uma referência para um objeto ConcreteSubject.
 * - Armazena o estado que deve permanecer consistente com o do sujeito.
 * - Implementa a interface de atualização de Observer para manter seu estado
 *   consistente com o do sujeito (observerState = subject.getState()).
 */
public class ConcreteObserver implements Observer {
    private final String name;
    private final ConcreteSubject subject;
    private String observerState;

    public ConcreteObserver(String name, ConcreteSubject subject) {
        this.name = name;
        this.subject = subject;
    }

    @Override
    public void update() {
        this.observerState = subject.getState();
        System.out.println("[" + name + "] Estado atualizado para: '" + observerState + "'");
    }

    public String getObserverState() {
        return observerState;
    }
}
