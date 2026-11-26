package br.edu.ifba.inf011.comportamental.observer.motivacao;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe abstrata Subject da seção 'Motivação' do padrão Observer (GoF).
 *
 * Gerencia a lista de visões dependentes (Observer) e as notifica sempre que
 * o estado dos dados da aplicação for alterado.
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

    public void notifyObservers() {
        for (Observer observer : new ArrayList<>(observers)) {
            observer.update();
        }
    }
}
