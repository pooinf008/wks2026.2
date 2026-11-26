package br.edu.ifba.inf011.comportamental.observer.motivacao;

/**
 * Interface Observer da seção 'Motivação' do padrão Observer (GoF).
 *
 * Permite que diferentes apresentações gráficas (tabela/planilha, gráfico de barras,
 * gráfico de pizza) sejam notificadas quando os dados subjacentes da aplicação mudarem,
 * sem acoplamento direto entre as visões.
 */
public interface Observer {
    void update();
}
