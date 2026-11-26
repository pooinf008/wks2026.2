package br.edu.ifba.inf011.comportamental.observer.motivacao;

/**
 * Objeto de dados subjacente da aplicação (ConcreteSubject) conforme o diagrama
 * da seção 'Motivação' do livro GoF (armazena os valores a, b e c compartilhados
 * entre planilha/tabela, gráfico de barras e gráfico de pizza).
 */
public class ApplicationData extends Subject {
    private int a;
    private int b;
    private int c;

    public ApplicationData(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public void setData(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
        notifyObservers();
    }

    public int getA() {
        return a;
    }

    public int getB() {
        return b;
    }

    public int getC() {
        return c;
    }
}
