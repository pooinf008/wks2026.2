package br.edu.ifba.inf011.comportamental.mediator.estrutura;

/**
 * Classe de demonstração da seção Estrutura do padrão Mediator (GoF).
 */
public class App {

    public static void main(String[] args) {
        ConcreteMediator mediator = new ConcreteMediator();

        ConcreteColleague1 colleague1 = new ConcreteColleague1(mediator);
        ConcreteColleague2 colleague2 = new ConcreteColleague2(mediator);

        mediator.setColleague1(colleague1);
        mediator.setColleague2(colleague2);

        colleague1.enviar("Olá do Colleague 1");
        colleague2.enviar("Resposta do Colleague 2");
    }
}
