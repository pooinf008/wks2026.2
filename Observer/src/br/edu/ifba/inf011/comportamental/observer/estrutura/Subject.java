package br.edu.ifba.inf011.comportamental.observer.estrutura;

import java.util.ArrayList;
import java.util.List;

/**
 * Participante: Subject (Sujeito)
 *
 * Conforme o GoF (seção Estrutura e Participantes):
 * - Conhece seus observadores. Qualquer número de objetos Observer pode observar
 *   um Subject.
 * - Fornece uma interface para anexar (attach) e desanexar (detach) objetos Observer.
 *
 * Nota Java: Em Java, java.lang.Object define public final void notify(), por isso
 * o método de notificação do diagrama GoF (Notify) é nomeado notifyObservers().
 */
public abstract class Subject {
    private final List<Observer> observers = new ArrayList<>();

    public void attach(Observer observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void detach(Observer observer) {
        observers.remove(observer);
    }

    /**
     * Equivale a Notify() no diagrama GoF:
     * for all o in observers { o.update(); }
     */
    public void notifyObservers() {
        for (Observer observer : new ArrayList<>(observers)) {
            observer.update();
        }
    }
}
