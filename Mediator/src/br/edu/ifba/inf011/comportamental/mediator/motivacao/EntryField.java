package br.edu.ifba.inf011.comportamental.mediator.motivacao;

/**
 * Classe <b>EntryField</b> (papel {@code ConcreteColleague}) da seção Motivação
 * do padrão Mediator (GoF).
 */
public class EntryField extends Widget {

    private String text = "";

    public EntryField(DialogDirector director) {
        super(director);
    }

    public void setText(String text) {
        this.text = text;
        System.out.println("EntryField: texto atualizado para \"" + this.text + "\"");
    }

    public String getText() {
        return text;
    }

    @Override
    public void handleMouse(MouseEvent event) {
        changed();
    }
}
