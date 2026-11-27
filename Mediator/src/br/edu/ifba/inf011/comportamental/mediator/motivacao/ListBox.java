package br.edu.ifba.inf011.comportamental.mediator.motivacao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Classe <b>ListBox</b> (papel {@code ConcreteColleague}) da seção Motivação
 * do padrão Mediator (GoF).
 */
public class ListBox extends Widget {

    private List<String> listItems = new ArrayList<>();
    private String selection = "";

    public ListBox(DialogDirector director) {
        super(director);
    }

    /**
     * Retorna o item atualmente selecionado na lista.
     *
     * @return texto do item selecionado
     */
    public String getSelection() {
        return selection;
    }

    /**
     * Define os itens exibidos pela lista.
     *
     * @param listItems lista de opções disponíveis
     */
    public void setList(List<String> listItems) {
        this.listItems = new ArrayList<>(listItems);
    }

    public List<String> getItems() {
        return Collections.unmodifiableList(listItems);
    }

    @Override
    public void handleMouse(MouseEvent event) {
        int index = event.getSelectedIndex();
        if (index >= 0 && index < listItems.size()) {
            this.selection = listItems.get(index);
            System.out.println("ListBox: item selecionado -> " + this.selection);
            changed();
        }
    }
}
