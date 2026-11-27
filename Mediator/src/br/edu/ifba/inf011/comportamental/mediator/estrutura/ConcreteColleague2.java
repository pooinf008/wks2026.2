package br.edu.ifba.inf011.comportamental.mediator.estrutura;

/**
 * Participante <b>ConcreteColleague2</b> da seção Estrutura do padrão Mediator (GoF).
 */
public class ConcreteColleague2 extends Colleague {

    public ConcreteColleague2(Mediator mediator) {
        super(mediator);
    }

    /**
     * Executa uma ação que notifica o mediador.
     *
     * @param mensagem conteúdo enviado ao mediador
     */
    public void enviar(String mensagem) {
        System.out.println("ConcreteColleague2 envia: " + mensagem);
        changed(mensagem);
    }

    /**
     * Reage a uma notificação encaminhada pelo mediador.
     *
     * @param mensagem conteúdo recebido
     */
    public void receber(String mensagem) {
        System.out.println("ConcreteColleague2 recebeu: " + mensagem);
    }
}
