package br.edu.ifba.inf011.comportamental.observer.estrutura;

/**
 * Participante: ConcreteSubject (Sujeito Concreto)
 *
 * Conforme o GoF (seção Estrutura e Participantes):
 * - Armazena o estado de interesse para os objetos ConcreteObserver.
 * - Envia uma notificação aos seus observadores quando seu estado muda.
 */
public class ConcreteSubject extends Subject {
    private String subjectState;

    public String getState() {
        return subjectState;
    }

    public void setState(String subjectState) {
        this.subjectState = subjectState;
        notifyObservers();
    }
}
