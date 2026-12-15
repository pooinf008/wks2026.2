package br.edu.ifba.inf011.comportamental.command.motivacao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Menu {

	private final String name;
	private final List<MenuItem> items = new ArrayList<>();

	public Menu(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

	public void add(MenuItem item) {
		this.items.add(item);
	}

	public List<MenuItem> getItems() {
		return Collections.unmodifiableList(this.items);
	}
}
