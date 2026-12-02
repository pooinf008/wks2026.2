package br.edu.ifba.inf011.comportamental.memento;

import java.util.ArrayDeque;
import java.util.Deque;

public class Caretaker {

    private final Deque<Narrow> mementoHistory = new ArrayDeque<>();

    public void pushMemento(Narrow memento) {
        this.mementoHistory.push(memento);
    }

    public Narrow popMemento() {
        if (mementoHistory.isEmpty())
            return null;
        return this.mementoHistory.pop();
    }
}