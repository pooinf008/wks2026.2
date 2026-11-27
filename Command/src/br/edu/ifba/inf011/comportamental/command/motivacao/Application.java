package br.edu.ifba.inf011.comportamental.command.motivacao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Classe Application da seção Motivação do padrão Command (GoF).
 * Gerencia os documentos abertos na aplicação.
 */
public class Application {

    private final List<Document> documents = new ArrayList<>();

    public void add(Document doc) {
        if (doc != null) {
            documents.add(doc);
            System.out.println("Application: documento '" + doc.getName() + "' adicionado.");
        }
    }

    public List<Document> getDocuments() {
        return Collections.unmodifiableList(documents);
    }
}
