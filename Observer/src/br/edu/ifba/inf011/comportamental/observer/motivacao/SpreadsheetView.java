package br.edu.ifba.inf011.comportamental.observer.motivacao;

/**
 * Visão de Planilha/Tabela (ConcreteObserver) da seção 'Motivação' do GoF.
 * Exibe os valores a, b e c em formato tabular e se atualiza automaticamente
 * quando ApplicationData sofre alterações.
 */
public class SpreadsheetView implements Observer {
    private final ApplicationData data;

    public SpreadsheetView(ApplicationData data) {
        this.data = data;
    }

    @Override
    public void update() {
        System.out.println("  [Planilha / Tabela]");
        System.out.println("    | Item | Valor |");
        System.out.println("    |  a   | " + String.format("%5d", data.getA()) + " |");
        System.out.println("    |  b   | " + String.format("%5d", data.getB()) + " |");
        System.out.println("    |  c   | " + String.format("%5d", data.getC()) + " |");
    }
}
