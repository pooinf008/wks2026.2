package br.edu.ifba.inf011.comportamental.tm.motivacao;

/**
 * Subclasse concreta MyDocument do diagrama da seção 'Motivação' do GoF.
 *
 * Implementa a etapa doRead() para ler o documento em seu formato específico.
 */
public class MyDocument extends Document {

    public MyDocument(String name) {
        super(name);
    }

    @Override
    public void doRead() {
        System.out.println("  [MyDocument] Lendo dados e estrutura do documento '" + getName() + "'.");
    }
}
