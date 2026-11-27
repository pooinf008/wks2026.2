package br.edu.ifba.inf011.comportamental.mediator.estrutura;

/**
 * Participante <b>ConcreteMediator</b> da seção Estrutura do padrão Mediator (GoF).
 * <p>
 * Implementa o comportamento cooperativo coordenando os objetos {@link Colleague};
 * conhece e mantém referências para seus colegas concretos.
 */
public class ConcreteMediator implements Mediator {

    private ConcreteColleague1 colleague1;
    private ConcreteColleague2 colleague2;

    public void setColleague1(ConcreteColleague1 colleague1) {
        this.colleague1 = colleague1;
    }

    public void setColleague2(ConcreteColleague2 colleague2) {
        this.colleague2 = colleague2;
    }

    @Override
    public void notificar(Colleague colleague, String evento) {
        if (colleague == colleague1 && colleague2 != null) {
            colleague2.receber(evento);
        } else if (colleague == colleague2 && colleague1 != null) {
            colleague1.receber(evento);
        }
    }
}
