package br.edu.ifba.inf011.comportamental.command.motivacao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Classe Menu da seção Motivação do padrão Command (GoF).
 * Agrupa itens de menu (MenuItem) do toolkit de interface gráfica.
 */
public class Menu {

    private final String name;
    private final List<MenuItem> items = new ArrayList<>();

    public Menu(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void add(MenuItem item) {
        if (item != null) {
            items.add(item);
        }
    }

    public List<MenuItem> getItems() {
        return Collections.unmodifiableList(items);
    }
}
