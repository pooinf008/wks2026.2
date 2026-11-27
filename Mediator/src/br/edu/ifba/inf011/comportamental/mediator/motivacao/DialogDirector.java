package br.edu.ifba.inf011.comportamental.mediator.motivacao;

/**
 * Classe abstrata <b>DialogDirector</b> (papel {@code Mediator}) da seção Motivação
 * do padrão Mediator (GoF).
 * <p>
 * Define a interface para que os widgets de uma caixa de diálogo notifiquem
 * alterações sem conhecerem uns aos outros diretamente.
 */
public abstract class DialogDirector {

    /**
     * Exibe a caixa de diálogo após criar seus widgets.
     */
    public void showDialog() {
        createWidgets();
    }

    /**
     * Chamado por um {@link Widget} quando seu estado é alterado.
     *
     * @param widget o widget que sofreu alteração
     */
    public abstract void widgetChanged(Widget widget);

    /**
     * Cria e inicializa os widgets pertencentes à caixa de diálogo.
     */
    protected abstract void createWidgets();
}
