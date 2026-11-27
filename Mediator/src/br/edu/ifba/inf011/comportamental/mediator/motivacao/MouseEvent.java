package br.edu.ifba.inf011.comportamental.mediator.motivacao;

/**
 * Representa um evento de mouse utilizado na seção Motivação do padrão Mediator (GoF).
 */
public class MouseEvent {

    private final int selectedIndex;

    public MouseEvent() {
        this(-1);
    }

    public MouseEvent(int selectedIndex) {
        this.selectedIndex = selectedIndex;
    }

    public int getSelectedIndex() {
        return selectedIndex;
    }
}
