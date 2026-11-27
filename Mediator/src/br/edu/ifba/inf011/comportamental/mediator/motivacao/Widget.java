package br.edu.ifba.inf011.comportamental.mediator.motivacao;

/**
 * Classe abstrata <b>Widget</b> (papel {@code Colleague}) da seção Motivação
 * do padrão Mediator (GoF).
 * <p>
 * Mantém uma referência para o {@link DialogDirector} responsável pela
 * coordenação da caixa de diálogo.
 */
public abstract class Widget {

    private final DialogDirector director;

    /**
     * Constrói um widget vinculado a um diretor de diálogo.
     *
     * @param director o diretor (mediador) da caixa de diálogo
     */
    public Widget(DialogDirector director) {
        this.director = director;
    }

    /**
     * Notifica o {@link DialogDirector} de que este widget foi alterado.
     */
    public void changed() {
        if (director != null) {
            director.widgetChanged(this);
        }
    }

    /**
     * Trata um evento de mouse direcionado a este widget.
     *
     * @param event evento de mouse recebido
     */
    public abstract void handleMouse(MouseEvent event);
}
