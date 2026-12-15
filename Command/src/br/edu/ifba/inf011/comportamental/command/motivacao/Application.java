package br.edu.ifba.inf011.comportamental.command.motivacao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Application {

	private final List<Document> documents = new ArrayList<>();

	public void add(Document document) {
		this.documents.add(document);
		System.out.println("Application adicionou o documento: " + document.getName());
	}

	public List<Document> getDocuments() {
		return Collections.unmodifiableList(this.documents);
	}
}
