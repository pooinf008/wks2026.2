package br.edu.ifba.inf011.comportamental.observer.motivacao;

/**
 * Visão de Gráfico de Barras (ConcreteObserver) da seção 'Motivação' do GoF.
 * Representa os mesmos dados de ApplicationData em barras proporcionais.
 */
public class BarChartView implements Observer {
    private final ApplicationData data;

    public BarChartView(ApplicationData data) {
        this.data = data;
    }

    @Override
    public void update() {
        System.out.println("  [Gráfico de Barras]");
        System.out.println("    a: " + repeat('*', Math.max(0, data.getA() / 5)) + " (" + data.getA() + ")");
        System.out.println("    b: " + repeat('*', Math.max(0, data.getB() / 5)) + " (" + data.getB() + ")");
        System.out.println("    c: " + repeat('*', Math.max(0, data.getC() / 5)) + " (" + data.getC() + ")");
    }

    private String repeat(char ch, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(ch);
        }
        return sb.toString();
    }
}
