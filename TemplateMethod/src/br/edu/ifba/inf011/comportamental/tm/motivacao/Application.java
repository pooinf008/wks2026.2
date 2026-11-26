package br.edu.ifba.inf011.comportamental.tm.motivacao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Classe abstrata Application da seção 'Motivação' do padrão Template Method (GoF).
 *
 * Define o algoritmo para abertura e leitura de um documento no método template
 * openDocument(String name), delegando às subclasses a verificação de suporte
 * (canOpenDocument), a criação do documento específico (doCreateDocument) e o
 * gancho de pré-abertura (aboutToOpenDocument).
 */
public abstract class Application {
    private final List<Document> docs = new ArrayList<>();

    /**
     * Método Template (openDocument): define o esqueleto do algoritmo para
     * abrir um documento armazenado em formato externo.
     */
    public final void openDocument(String name) {
        if (!canOpenDocument(name)) {
            // Não pode tratar este documento
            System.out.println("[Application] Não é possível abrir o documento: " + name);
            return;
        }

        Document doc = doCreateDocument(name);

        if (doc != null) {
            addDocument(doc);
            aboutToOpenDocument(doc);
            doc.open();
            doc.doRead();
        }
    }

    public void addDocument(Document doc) {
        docs.add(doc);
        System.out.println("  [Application] Documento adicionado à aplicação: " + doc.getName());
    }

    public List<Document> getDocuments() {
        return Collections.unmodifiableList(docs);
    }

    /**
     * Operação primitiva abstrata (Factory Method) para criar o objeto Document
     * específico da subclasse de aplicação.
     */
    protected abstract Document doCreateDocument(String name);

    /**
     * Operação primitiva abstrata para verificar se o documento pode ser aberto
     * pela aplicação.
     */
    protected abstract boolean canOpenDocument(String name);

    /**
     * Operação gancho (hook) que permite às subclasses executarem ações antes
     * que o documento seja efetivamente aberto.
     */
    protected void aboutToOpenDocument(Document doc) {
        // Implementação padrão vazia (hook opcional)
    }
}
