package br.edu.ifba.inf011.comportamental.mediator.motivacao;

/**
 * Classe <b>Button</b> (papel {@code ConcreteColleague}) da seção Motivação
 * do padrão Mediator (GoF).
 */
public class Button extends Widget {

    private String text = "";

    public Button(DialogDirector director) {
        super(director);
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    public void handleMouse(MouseEvent event) {
        System.out.println("Button [" + text + "]: clicado");
        changed();
    }
}
