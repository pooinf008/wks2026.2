package br.edu.ifba.inf011.comportamental.tm.motivacao;

/**
 * Classe abstrata Document da seção 'Motivação' do padrão Template Method (GoF).
 *
 * Representa a informação em um documento após sua leitura a partir de um arquivo
 * externo. Define operações comuns de gerenciamento (open, save, close) e a
 * operação primitiva abstrata doRead(), especializada pelas subclasses.
 */
public abstract class Document {
    private String name;

    public Document(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void open() {
        System.out.println("  [Document] Abrindo documento: " + name);
    }

    public void save() {
        System.out.println("  [Document] Salvando documento: " + name);
    }

    public void close() {
        System.out.println("  [Document] Fechando documento: " + name);
    }

    /**
     * Operação primitiva abstrata responsável por ler o conteúdo específico
     * do documento a partir de seu formato externo.
     */
    public abstract void doRead();
}
