package br.edu.ifba.inf011.comportamental.observer.motivacao;

/**
 * Visão de Gráfico de Pizza (ConcreteObserver) da seção 'Motivação' do GoF.
 * Exibe a participação percentual de cada item (a, b, c) de ApplicationData.
 */
public class PieChartView implements Observer {
    private final ApplicationData data;

    public PieChartView(ApplicationData data) {
        this.data = data;
    }

    @Override
    public void update() {
        int total = data.getA() + data.getB() + data.getC();
        double pctA = total > 0 ? (data.getA() * 100.0) / total : 0.0;
        double pctB = total > 0 ? (data.getB() * 100.0) / total : 0.0;
        double pctC = total > 0 ? (data.getC() * 100.0) / total : 0.0;

        System.out.println("  [Gráfico de Pizza]");
        System.out.printf("    a: %.1f%% | b: %.1f%% | c: %.1f%%%n", pctA, pctB, pctC);
    }
}
