package br.edu.ifba.inf011.comportamental.tm.motivacao;

/**
 * Subclasse concreta MyApplication do diagrama da seção 'Motivação' do GoF.
 *
 * Sobrescreve as operações primitivas canOpenDocument e doCreateDocument, além
 * do hook aboutToOpenDocument, mantendo inalterado o algoritmo de openDocument.
 */
public class MyApplication extends Application {

    @Override
    protected boolean canOpenDocument(String name) {
        return name != null && name.endsWith(".mydoc");
    }

    @Override
    protected Document doCreateDocument(String name) {
        System.out.println("  [MyApplication] Criando instância de MyDocument para '" + name + "'");
        return new MyDocument(name);
    }

    @Override
    protected void aboutToOpenDocument(Document doc) {
        System.out.println("  [MyApplication] Preparando ambiente antes de abrir '" + doc.getName() + "'");
    }
}
