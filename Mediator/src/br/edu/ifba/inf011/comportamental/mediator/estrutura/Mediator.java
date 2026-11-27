package br.edu.ifba.inf011.comportamental.mediator.estrutura;

/**
 * Participante <b>Mediator</b> da seção Estrutura do padrão Mediator (GoF).
 * <p>
 * Define uma interface para comunicação com objetos {@link Colleague}.
 */
public interface Mediator {

    /**
     * Notifica o mediador de que um colega sofreu alteração e precisa
     * coordenar a comunicação com outros colegas.
     *
     * @param colleague o colega que originou a notificação
     * @param evento    descrição ou dado do evento ocorrido
     */
    void notificar(Colleague colleague, String evento);
}
