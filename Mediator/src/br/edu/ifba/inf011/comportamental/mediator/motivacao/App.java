package br.edu.ifba.inf011.comportamental.mediator.motivacao;

/**
 * Classe de demonstração da seção Motivação do padrão Mediator (GoF).
 */
public class App {

    public static void main(String[] args) {
        FontDialogDirector dialog = new FontDialogDirector();
        dialog.showDialog();

        // Simula o usuário selecionando a segunda fonte ("Helvetica") na ListBox
        dialog.getFontList().handleMouse(new MouseEvent(1));

        // Simula o usuário clicando no botão OK
        dialog.getOkButton().handleMouse(new MouseEvent());

        // Simula o usuário selecionando outra fonte e clicando em Cancel
        dialog.getFontList().handleMouse(new MouseEvent(2));
        dialog.getCancelButton().handleMouse(new MouseEvent());
    }
}
