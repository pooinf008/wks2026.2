package br.edu.ifba.inf011.comportamental.observer.motivacao;

/**
 * Classe cliente que demonstra a seção 'Motivação' do padrão Observer (GoF):
 * múltiplas apresentações independentes (Planilha, Gráfico de Barras e Gráfico
 * de Pizza) mantendo consistência automática com um único objeto de dados.
 */
public class Cliente {

    public static void main(String[] args) {
        System.out.println("=================================================================");
        System.out.println(" DEMONSTRAÇÃO: OBSERVER (MOTIVAÇÃO DO LIVRO GOF)                 ");
        System.out.println(" Dados da Aplicação e Múltiplas Apresentações Independentes      ");
        System.out.println("=================================================================\n");

        ApplicationData data = new ApplicationData(50, 30, 20);

        Observer spreadsheet = new SpreadsheetView(data);
        Observer barChart = new BarChartView(data);
        Observer pieChart = new PieChartView(data);

        data.attach(spreadsheet);
        data.attach(barChart);
        data.attach(pieChart);

        System.out.println("--- Estado inicial dos dados (a=50, b=30, c=20) ---");
        data.notifyObservers();

        System.out.println("\n--- Usuário altera os dados na planilha (a=20, b=50, c=30) ---");
        data.setData(20, 50, 30);

        System.out.println("\n--- Usuário fecha o Gráfico de Pizza e altera os dados (a=60, b=20, c=20) ---");
        data.detach(pieChart);
        data.setData(60, 20, 20);

        System.out.println("\n=================================================================");
    }
}
