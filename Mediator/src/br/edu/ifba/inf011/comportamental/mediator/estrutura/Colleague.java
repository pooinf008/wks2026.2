package br.edu.ifba.inf011.comportamental.mediator.estrutura;

/**
 * Participante <b>Colleague</b> da seção Estrutura do padrão Mediator (GoF).
 * <p>
 * Cada classe {@code Colleague} conhece seu objeto {@link Mediator} e se
 * comunica com ele sempre que, de outra forma, teria se comunicado diretamente
 * com outro colega.
 */
public abstract class Colleague {

    protected Mediator mediator;

    /**
     * Constrói um colega associado a um mediador.
     *
     * @param mediator o mediador responsável pela coordenação
     */
    public Colleague(Mediator mediator) {
        this.mediator = mediator;
    }

    /**
     * Notifica o mediador sobre uma mudança de estado neste colega.
     *
     * @param evento descrição ou dado do evento ocorrido
     */
    protected void changed(String evento) {
        if (mediator != null) {
            mediator.notificar(this, evento);
        }
    }
}
