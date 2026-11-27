package br.edu.ifba.inf011.comportamental.mediator.motivacao;

import java.util.List;

/**
 * Classe <b>FontDialogDirector</b> (papel {@code ConcreteMediator}) da seção Motivação
 * do padrão Mediator (GoF).
 * <p>
 * Coordena as interações entre os widgets ({@link Button}, {@link ListBox},
 * {@link EntryField}) de uma caixa de diálogo de seleção de fontes.
 */
public class FontDialogDirector extends DialogDirector {

    private Button ok;
    private Button cancel;
    private ListBox fontList;
    private EntryField fontName;

    @Override
    protected void createWidgets() {
        ok = new Button(this);
        ok.setText("OK");

        cancel = new Button(this);
        cancel.setText("Cancel");

        fontList = new ListBox(this);
        fontList.setList(List.of("Times", "Helvetica", "Courier", "Arial"));

        fontName = new EntryField(this);
    }

    @Override
    public void widgetChanged(Widget changedWidget) {
        if (changedWidget == fontList) {
            fontName.setText(fontList.getSelection());
        } else if (changedWidget == ok) {
            System.out.println("FontDialogDirector: aplicando fonte \"" + fontName.getText() + "\" e fechando diálogo.");
        } else if (changedWidget == cancel) {
            System.out.println("FontDialogDirector: cancelando operação e fechando diálogo.");
        }
    }

    public Button getOkButton() {
        return ok;
    }

    public Button getCancelButton() {
        return cancel;
    }

    public ListBox getFontList() {
        return fontList;
    }

    public EntryField getFontName() {
        return fontName;
    }
}
